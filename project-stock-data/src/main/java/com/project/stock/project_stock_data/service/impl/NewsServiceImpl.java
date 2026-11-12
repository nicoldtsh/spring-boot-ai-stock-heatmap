package com.project.stock.project_stock_data.service.impl;

import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_stock_data.dto.NewsItemDTO;
import com.project.stock.project_stock_data.service.NewsService;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NewsServiceImpl implements NewsService {

  private final RestTemplate restTemplate;

  @Value(value = "${data-provider.base-url}")
  private String dataProviderBaseUrl;

  @Value(value = "${data-provider.path.news}")
  private String newsPath;

  public NewsServiceImpl(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  @Override
  public List<NewsItemDTO> getNews(String symbol) {
    try {
      String url = dataProviderBaseUrl + newsPath + "/" + symbol;
      log.info("Calling data-provider: {}", url);
      List<NewsItemDTO> result = this.restTemplate.exchange( //
          url, //
          HttpMethod.GET, //
          null, new ParameterizedTypeReference<List<NewsItemDTO>>() {}) //
          .getBody();
      return result != null ? result : Collections.emptyList();
    } catch (Exception e) {
      log.error("Failed to get news for {}: {}", symbol, e.getMessage(), e);
      return Collections.emptyList();
    }


  }
}
