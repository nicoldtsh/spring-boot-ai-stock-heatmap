package com.project.stock.project_heatmap_ui.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_heatmap_ui.model.dto.NewsAnalysisResponse;
import com.project.stock.project_heatmap_ui.service.NewsService;


@Service
public class NewsServiceImpl implements NewsService {

  private final RestTemplate restTemplate;

  @Value(value = "${stock-data.base-url}")
  private String stockDataBaseUrl;

  @Value(value = "${stock-data.path.news}")
  private String newsPath;

  public NewsServiceImpl(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  @Override
  public NewsAnalysisResponse getNews(String symbol) {

    String url = stockDataBaseUrl + newsPath + "/" + symbol;

    try {
      return this.restTemplate.getForObject(url, NewsAnalysisResponse.class);
    } catch (Exception e) {
      return null;
    }
  }
}
