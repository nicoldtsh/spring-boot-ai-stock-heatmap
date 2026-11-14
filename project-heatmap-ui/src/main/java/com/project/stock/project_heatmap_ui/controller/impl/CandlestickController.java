package com.project.stock.project_heatmap_ui.controller.impl;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.project.stock.project_heatmap_ui.controller.CandlestickOperation;
import com.project.stock.project_heatmap_ui.service.NewsService;
import com.project.stock.project_heatmap_ui.service.OhlcService;


@Controller
public class CandlestickController implements CandlestickOperation {

  private final OhlcService ohlcService;
  private final NewsService newsService;

  public CandlestickController(OhlcService ohlcService,
      NewsService newsService) {
    this.ohlcService = ohlcService;
    this.newsService = newsService;
  }

  @Override
  public String candlestick(String symbol, Model model) {
    model.addAttribute("symbol", symbol);
    model.addAttribute("ohlcData", ohlcService.getOhlc(symbol));
    model.addAttribute("newsAnalysis", newsService.getNews(symbol));
    return "candlestick";
  }
}
