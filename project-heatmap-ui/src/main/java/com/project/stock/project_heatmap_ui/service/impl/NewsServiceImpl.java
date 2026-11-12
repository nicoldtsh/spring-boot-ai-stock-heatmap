package com.project.stock.project_heatmap_ui.service.impl;

import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_heatmap_ui.model.dto.NewsItemResponse;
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
  public List<NewsItemResponse> getNews(String symbol) {

    String url = stockDataBaseUrl + newsPath + "/" + symbol;
    List<NewsItemResponse> result = null;

    try {
      result = this.restTemplate.exchange( //
          url, //
          HttpMethod.GET, //
          null, //
          new ParameterizedTypeReference<List<NewsItemResponse>>() {}) //
          .getBody();
    } catch (Exception e) {
      return Collections.emptyList();
    }
    return result != null ? result : Collections.emptyList();
  }
}
