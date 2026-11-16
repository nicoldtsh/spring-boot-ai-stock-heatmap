let chart = null;
let currentData = [];
let currentZoomNode = null;

function getColor(changePercent) {
  if (changePercent == null || isNaN(changePercent)) return "#484f58";
  if (changePercent <= -3) return "#d32f2f";
  if (changePercent <= -1) return "#f44336";
  if (changePercent < 1) return "#888888";
  if (changePercent < 3) return "#4caf50";
  return "#2e7d32";
}

function buildTreeData(items) {
  const sectorMap = {};

  items.forEach((item) => {
    const sector = item.sector || "Unknown";
    const sub = item.subIndustry || "Other";

    if (!sectorMap[sector]) sectorMap[sector] = {};
    if (!sectorMap[sector][sub]) sectorMap[sector][sub] = [];

    sectorMap[sector][sub].push({
      name: item.symbol,
      value: item.marketCap || 1,
      changePercent: item.changePercent || 0,
      lastUpdated: item.lastUpdated || null,
      itemStyle: { color: getColor(item.changePercent) },
    });
  });

  return Object.keys(sectorMap).map((sector) => ({
    name: sector,
    id: sector,
    children: Object.keys(sectorMap[sector]).map((sub) => ({
      name: sub,
      id: sector + "/" + sub,
      children: sectorMap[sector][sub].map((stock) => ({
        ...stock,
        id: stock.name,
      })),
    })),
  }));
}

function populateDropdowns(items) {
  const sectorSelect = document.getElementById("sectorSelect");
  const subSelect = document.getElementById("subIndustrySelect");
  const sectors = [...new Set(items.map((i) => i.sector || "Unknown"))].sort();

  sectorSelect.innerHTML = '<option value="">All Sectors</option>';
  sectors.forEach((s) => {
    const opt = document.createElement("option");
    opt.value = s;
    opt.textContent = s;
    sectorSelect.appendChild(opt);
  });

  sectorSelect.onchange = () => {
    const sector = sectorSelect.value;
    subSelect.disabled = !sector;
    subSelect.innerHTML = '<option value="">All Sub-Industries</option>';
    if (sector) {
      const subs = [
        ...new Set(
          items
            .filter((i) => (i.sector || "Unknown") === sector)
            .map((i) => i.subIndustry || "Other"),
        ),
      ].sort();
      subs.forEach((sub) => {
        const opt = document.createElement("option");
        opt.value = sub;
        opt.textContent = sub;
        subSelect.appendChild(opt);
      });
    }
    applyFilter();
  };

  subSelect.onchange = () => {
    applyFilter();
  };
}

function applyFilter() {
  const sector = document.getElementById("sectorSelect").value;
  const sub = document.getElementById("subIndustrySelect").value;

  if (sub && sector) {
    currentZoomNode = sector + "/" + sub;
  } else if (sector) {
    currentZoomNode = sector;
  } else {
    currentZoomNode = null;
  }

  renderHeatmap(currentData);
}

function searchStock() {
  const query = document
    .getElementById("searchInput")
    .value.trim()
    .toUpperCase();
  if (!query) return;

  const found = currentData.find((i) => i.symbol === query);
  if (found) {
    document.getElementById("sectorSelect").value = found.sector || "";
    document.getElementById("sectorSelect").dispatchEvent(new Event("change"));
    setTimeout(() => {
      document.getElementById("subIndustrySelect").value =
        found.subIndustry || "";
      document
        .getElementById("subIndustrySelect")
        .dispatchEvent(new Event("change"));
    }, 50);
  } else {
    alert("Symbol not found");
  }
}

function updateBackButton() {
  document.getElementById("backBtn").disabled = !currentZoomNode;
}

function renderHeatmap(items) {
  if (!chart) {
    chart = echarts.init(document.getElementById("heatmap"), "dark");
  }

  const treeData = buildTreeData(items);

  const option = {
    backgroundColor: "#0d1117",
    tooltip: {
      backgroundColor: "#21262d",
      borderColor: "#30363d",
      textStyle: { color: "#e6edf3" },
      formatter: function (info) {
        const d = info.data;
        if (!d || d.children) return d.name || "";
        const change = d.changePercent || 0;
        const sign = change >= 0 ? "+" : "";
        const cap =
          d.value >= 1e12
            ? (d.value / 1e12).toFixed(2) + "T"
            : d.value >= 1e9
              ? (d.value / 1e9).toFixed(2) + "B"
              : (d.value / 1e6).toFixed(2) + "M";
        return `<b>${d.name}</b><br/>Change: ${sign}${change.toFixed(2)}%<br/>Market Cap: ${cap}<br/>Updated: ${d.lastUpdated || "N/A"}`;
      },
    },
    series: [
      {
        type: "treemap",
        data: treeData,
        width: "100%",
        height: "100%",
        roam: false,
        nodeClick: false,
        breadcrumb: {
          show: true,
          height: 28,
          itemStyle: {
            color: "#21262d",
            borderColor: "#30363d",
            textStyle: { color: "#e6edf3", fontSize: 12 },
          },
        },
        label: {
          show: true,
          formatter: function (params) {
            const d = params.data;
            if (d.children) return d.name;
            const change = d.changePercent || 0;
            const sign = change >= 0 ? "+" : "";
            const updated = d.lastUpdated
              ? d.lastUpdated.slice(11, 16)
              : "--:--";
            return `{symbol|${d.name}}\n{change|${sign}${change.toFixed(2)}%}\n{updated|${updated}}`;
          },
          rich: {
            symbol: {
              fontSize: 14,
              fontWeight: "bold",
              color: "#fff",
              lineHeight: 18,
            },
            change: {
              fontSize: 12,
              color: "#e6edf3",
              lineHeight: 14,
              fontWeight: "bold",
            },
            updated: { fontSize: 11, color: "#e6edf3", lineHeight: 13 },
          },
        },
        upperLabel: {
          show: true,
          height: 24,
          color: "#e6edf3",
          backgroundColor: "#161b22",
          fontSize: 13,
          fontWeight: "600",
        },
        itemStyle: {
          borderColor: "#0d1117",
          borderWidth: 1,
          gapWidth: 1,
        },
        emphasis: {
          upperLabel: {
            color: "#58a6ff",
            backgroundColor: "#30363d",
          },
          itemStyle: {
            borderColor: "#58a6ff",
            borderWidth: 2,
          },
        },
        levels: [
          {
            itemStyle: { borderWidth: 4, gapWidth: 4, borderColor: "#0d1117" },
            upperLabel: {
              show: true,
              height: 28,
              fontSize: 15,
              fontWeight: "bold",
            },
            emphasis: {
              upperLabel: { color: "#58a6ff", backgroundColor: "#30363d" },
            },
          },
          {
            itemStyle: { borderWidth: 2, gapWidth: 2, borderColor: "#161b22" },
            upperLabel: { show: true, height: 22, fontSize: 12 },
            emphasis: {
              upperLabel: { color: "#58a6ff", backgroundColor: "#30363d" },
            },
          },
          {
            itemStyle: { borderWidth: 1, gapWidth: 1 },
          },
        ],
      },
    ],
  };

  chart.setOption(option, true);

  if (currentZoomNode) {
    setTimeout(() => {
      chart.dispatchAction({
        type: "treemapZoomToNode",
        seriesIndex: 0,
        targetNodeId: currentZoomNode,
      });
    }, 200);
  }

  chart.off("click");
  chart.on("click", function (params) {
    if (!params.data) return;

    if (params.data.children && params.data.children.length > 0) {
      currentZoomNode = params.data.id;
      chart.dispatchAction({
        type: "treemapZoomToNode",
        seriesIndex: 0,
        targetNodeId: params.data.id,
      });
      updateBackButton();
    } else {
      window.location.href =
        "/candlestick/" + encodeURIComponent(params.data.name);
    }
  });

  updateBackButton();
}

document.getElementById("backBtn").onclick = () => {
  if (chart) {
    currentZoomNode = null;
    const sectorSelect = document.getElementById("sectorSelect");
    const subSelect = document.getElementById("subIndustrySelect");
    sectorSelect.value = "";
    subSelect.value = "";
    subSelect.disabled = true;
    chart.dispatchAction({
      type: "treemapRootToNode",
      seriesIndex: 0,
    });
    updateBackButton();
  }
};

document.getElementById("searchInput").addEventListener("keypress", (e) => {
  if (e.key === "Enter") searchStock();
});

if (initialData && initialData.data) {
  currentData = initialData.data;
  populateDropdowns(currentData);
  renderHeatmap(currentData);
}

setInterval(() => {
  fetch("/api/heatmap")
    .then((res) => res.json())
    .then((response) => {
      currentData = response.data || [];
      console.log("Refreshed data", currentData.length, "stocks");
      applyFilter();
    })
    .catch((err) => console.error(err));
}, 10000);

window.addEventListener("resize", () => {
  if (chart) chart.resize();
});
