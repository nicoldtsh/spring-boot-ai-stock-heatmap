package com.project.stock.project_stock_data.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.project.stock.project_stock_data.dto.HeatmapResponseDTO;

@RequestMapping("/api/v1")
public interface HeatMapDataOperation {

  @GetMapping("/heatmap")
  HeatmapResponseDTO getHeatmapData();
}
