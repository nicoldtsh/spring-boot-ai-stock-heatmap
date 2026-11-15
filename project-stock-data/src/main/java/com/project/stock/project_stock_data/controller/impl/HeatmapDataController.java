package com.project.stock.project_stock_data.controller.impl;

import org.springframework.web.bind.annotation.RestController;
import com.project.stock.project_stock_data.controller.HeatMapDataOperation;
import com.project.stock.project_stock_data.dto.HeatmapResponseDTO;
import com.project.stock.project_stock_data.service.HeatmapDataService;

@RestController
public class HeatmapDataController implements HeatMapDataOperation {

  private final HeatmapDataService heatmapDataService;

  public HeatmapDataController(HeatmapDataService heatmapDataService) {
    this.heatmapDataService = heatmapDataService;
  }

  @Override
  public HeatmapResponseDTO getHeatmapData() {
    return this.heatmapDataService.getHeatmapData();
  }
}
