package com.project.stock.project_data_provider.controller.impl;

import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.stock.project_data_provider.controller.NewsOperation;
import com.project.stock.project_data_provider.dto.NewsDTO;
import com.project.stock.project_data_provider.service.NewsService;

@RestController
@RequestMapping("/api/v1")
public class NewsController implements NewsOperation {

  private final NewsService newsService;

  public NewsController(NewsService newsService) {
    this.newsService = newsService;
  }

  @Override
  public List<NewsDTO> getCompanyNews(String symbol) {
    return this.newsService.getCompanyNews(symbol);
  }
}
