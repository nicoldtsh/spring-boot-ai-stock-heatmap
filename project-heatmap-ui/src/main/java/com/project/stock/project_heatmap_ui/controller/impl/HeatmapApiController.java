package com.project.stock.project_heatmap_ui.controller.impl;

import org.springframework.web.bind.annotation.RestController;
import com.project.stock.project_heatmap_ui.controller.HeatmapApiOperation;
import com.project.stock.project_heatmap_ui.model.dto.HeatmapResponse;
import com.project.stock.project_heatmap_ui.service.impl.HeatmapService;

@RestController
public class HeatmapApiController implements HeatmapApiOperation {

  private final HeatmapService heatmapService;

  public HeatmapApiController(HeatmapService heatmapService) {
    this.heatmapService = heatmapService;
  }

  @Override
  public HeatmapResponse getHeatMapData() {
    return this.heatmapService.getHeatmapData();
  }
}
