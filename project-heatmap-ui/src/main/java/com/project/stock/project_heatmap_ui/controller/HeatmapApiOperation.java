package com.project.stock.project_heatmap_ui.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.project.stock.project_heatmap_ui.model.dto.HeatmapResponse;

@RequestMapping("/api/heatmap")
public interface HeatmapApiOperation {

  @GetMapping
  public HeatmapResponse getHeatMapData();
}
