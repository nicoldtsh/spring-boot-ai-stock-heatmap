console.log("Initial heatmap data:", initialData);

// Example: refresh every 10 seconds
setInterval(() => {
  fetch("/api/heatmap")
    .then((res) => res.json())
    .then((response) => {
      const data = response.data; // 取出裡面的陣列
      console.log("Refreshed data", data.length, "stocks");
      // TODO: update heatmap visualization
    })
    .catch((err) => console.error(err));
}, 10000);
