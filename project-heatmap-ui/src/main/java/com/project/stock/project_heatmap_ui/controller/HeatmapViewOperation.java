package com.project.stock.project_heatmap_ui.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

public interface HeatmapViewOperation {

  @GetMapping(value = "/")
  public String index(Model model);

}
