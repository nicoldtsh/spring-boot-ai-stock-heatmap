let chart = null;

function renderHeatmap(items) {
    if (!chart) {
        chart = echarts.init(document.getElementById('heatmap'));
    }

    // Group by sector for better visualization
    const sectors = {};
    items.forEach(item => {
        const sector = item.sector || 'Unknown';
        if (!sectors[sector]) sectors[sector] = [];
        sectors[sector].push({
            name: item.symbol,
            value: item.marketCap || 1,
            changePercent: item.changePercent || 0,
            itemStyle: {
                color: getColor(item.changePercent)
            }
        });
    });

    const seriesData = Object.keys(sectors).map(sector => ({
        name: sector,
        children: sectors[sector]
    }));

    const option = {
        tooltip: {
            formatter: function (info) {
                const data = info.data;
                return `${data.name}<br/>Change: ${(data.changePercent || 0).toFixed(2)}%<br/>Market Cap: ${data.value}`;
            }
        },
        series: [{
            type: 'treemap',
            data: seriesData,
            label: {
                show: true,
                formatter: '{b}'
            },
            upperLabel: {
                show: true,
                height: 30
            },
            itemStyle: {
                borderColor: '#fff'
            },
            levels: [
                {
                    itemStyle: {
                        borderWidth: 3,
                        gapWidth: 3
                    }
                },
                {
                    colorSaturation: [0.3, 0.6],
                    itemStyle: {
                        borderWidth: 1,
                        gapWidth: 1,
                        borderColorSaturation: 0.7
                    }
                }
            ]
        }]
    };

    chart.setOption(option);
}

function getColor(changePercent) {
    if (changePercent == null) return '#888';
    if (changePercent > 0) {
        const intensity = Math.min(changePercent / 5, 1);
        return `rgb(${Math.round(255 * (1 - intensity))}, ${Math.round(100 + 155 * intensity)}, ${Math.round(100 * (1 - intensity))})`;
    } else {
        const intensity = Math.min(Math.abs(changePercent) / 5, 1);
        return `rgb(${Math.round(200 + 55 * intensity)}, ${Math.round(100 * (1 - intensity))}, ${Math.round(100 * (1 - intensity))})`;
    }
}

// Initial render
if (initialData && initialData.data) {
    renderHeatmap(initialData.data);
}

// Refresh every 10 seconds
setInterval(() => {
    fetch('/api/heatmap')
        .then(res => res.json())
        .then(response => {
            const data = response.data || [];
            console.log("Refreshed data", data.length, "stocks");
            renderHeatmap(data);
        })
        .catch(err => console.error(err));
}, 10000);

window.addEventListener('resize', () => {
    if (chart) chart.resize();
});