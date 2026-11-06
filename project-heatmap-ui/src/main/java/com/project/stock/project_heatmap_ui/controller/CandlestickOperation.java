package com.project.stock.project_heatmap_ui.controller;


import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

public interface CandlestickOperation {

  @GetMapping("/candlestick/{symbol}")
  String candlestick(@PathVariable String symbol, Model model);
}
