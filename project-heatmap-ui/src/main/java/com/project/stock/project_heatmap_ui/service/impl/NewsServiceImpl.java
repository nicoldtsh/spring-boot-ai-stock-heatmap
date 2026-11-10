package com.project.stock.project_heatmap_ui.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_heatmap_ui.service.NewsService;
import lombok.Value;

@Service 
public class NewsServiceImpl implements NewsService {
  
  private final RestTemplate restTemplate;

  @Value (value = "${data-provider.base}")
  private String dataProviderBaseUrl;
}
