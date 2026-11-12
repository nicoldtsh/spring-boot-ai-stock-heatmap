package com.project.stock.project_stock_data.controller.impl;

import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import com.project.stock.project_stock_data.controller.NewsOperation;
import com.project.stock.project_stock_data.dto.NewsItemDTO;
import com.project.stock.project_stock_data.service.NewsService;

@RestController
public class NewsController implements NewsOperation {
  private final NewsService newsService;

  public NewsController(NewsService newsService) {
    this.newsService = newsService;
  }

  @Override
  public List<NewsItemDTO> getNews(String symbol) {
    return this.newsService.getNews(symbol);
  }
}
