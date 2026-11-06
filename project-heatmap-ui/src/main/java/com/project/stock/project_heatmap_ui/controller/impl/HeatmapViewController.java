package com.project.stock.project_heatmap_ui.controller.impl;

import org.springframework.stereotype.Controller;
import com.project.stock.project_heatmap_ui.controller.HeatmapViewOperation;
import com.project.stock.project_heatmap_ui.service.impl.HeatmapService;
import org.springframework.ui.Model;

@Controller
public class HeatmapViewController implements HeatmapViewOperation {

  private final HeatmapService heatmapService;

  public HeatmapViewController(HeatmapService heatmapService) {
    this.heatmapService = heatmapService;
  }

  @Override
  public String index(Model model) {
    model.addAttribute("initialData", this.heatmapService.getHeatmapData());
    return "index";
  }

}
