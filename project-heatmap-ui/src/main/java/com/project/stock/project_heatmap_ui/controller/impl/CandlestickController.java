package com.project.stock.project_heatmap_ui.controller.impl;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.client.RestClientException;
import com.project.stock.project_heatmap_ui.controller.CandlestickOperation;
import com.project.stock.project_heatmap_ui.model.dto.NewsAnalysisResponse;
import com.project.stock.project_heatmap_ui.service.NewsService;
import com.project.stock.project_heatmap_ui.service.OhlcService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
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

    try {
      NewsAnalysisResponse newsAnalysis = newsService.getNews(symbol);
      model.addAttribute("newsAnalysis", newsAnalysis);
      model.addAttribute("newsUnavailable", false);
    } catch (RestClientException e) {
      log.warn("News analysis temporarily unavailable for symbol: {}", symbol);
      model.addAttribute("newsAnalysis", null);
      model.addAttribute("newsUnavailable", true);
    }


    return "candlestick";
  }
}
