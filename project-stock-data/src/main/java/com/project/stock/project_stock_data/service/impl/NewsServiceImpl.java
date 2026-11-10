package com.project.stock.project_stock_data.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_stock_data.dto.NewsItemDTO;
import com.project.stock.project_stock_data.service.NewsService;

@Service 
public class NewsServiceImpl implements NewsService {
  
  private final RestTemplate restTemplate;

  @Value (value = "data-provider.base-url")
  private String dataProviderBaseUrl;

  public NewsServiceImpl(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  @Override
  public List<NewsItemDTO> getNews(String symbol) {
    try {
      String url = dataProviderBaseUrl + 
    }
    return null;
  }
}
