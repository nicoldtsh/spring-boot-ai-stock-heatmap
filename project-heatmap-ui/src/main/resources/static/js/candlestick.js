const chart = echarts.init(document.getElementById("candlestick"), "dark");

// Reverse to chronological order (oldest first)
const sorted = [...ohlcData].reverse();

const dates = sorted.map((d) => d.tradeDate);
const values = sorted.map((d) => [d.open, d.close, d.low, d.high]);
const volumes = sorted.map((d) => d.volume);

const option = {
  backgroundColor: "#0d1117",
  // title: {
  //     text: symbol + ' Candlestick',
  //     left: 'center',
  //     textStyle: { color: '#e6edf3' }
  // },
  tooltip: {
    trigger: "axis",
    axisPointer: { type: "cross" },
  },
  legend: {
    data: ["Candlestick", "Volume"],
    textStyle: { color: "#e6edf3" },
    top: 10,
  },
  grid: [
    { left: "10%", right: "8%", top: 60, height: "50%" },
    { left: "10%", right: "8%", top: "70%", height: "15%" },
  ],
  xAxis: [
    {
      type: "category",
      data: dates,
      scale: true,
      boundaryGap: false,
      axisLine: { lineStyle: { color: "#30363d" } },
      splitLine: { show: false },
      axisLabel: { color: "#8b949e" },
    },
    {
      type: "category",
      gridIndex: 1,
      data: dates,
      axisLabel: { show: false },
    },
  ],
  yAxis: [
    {
      scale: true,
      splitArea: { show: true },
      axisLabel: { color: "#8b949e" },
      splitLine: { lineStyle: { color: "#21262d" } },
    },
    {
      scale: true,
      gridIndex: 1,
      splitNumber: 2,
      axisLabel: { show: false },
      axisLine: { show: false },
      axisTick: { show: false },
      splitLine: { show: false },
    },
  ],
  dataZoom: [
    { type: "inside", xAxisIndex: [0, 1], start: 80, end: 100 },
    {
      show: true,
      xAxisIndex: [0, 1],
      type: "slider",
      bottom: 10,
      start: 80,
      end: 100,
    },
  ],
  series: [
    {
      name: "Candlestick",
      type: "candlestick",
      data: values,
      itemStyle: {
        color: "#26a69a",
        color0: "#ef5350",
        borderColor: "#26a69a",
        borderColor0: "#ef5350",
      },
    },
    {
      name: "Volume",
      type: "bar",
      xAxisIndex: 1,
      yAxisIndex: 1,
      data: volumes,
      itemStyle: { color: "#58a6ff" },
    },
  ],
};

chart.setOption(option);

window.addEventListener("resize", () => chart.resize());
