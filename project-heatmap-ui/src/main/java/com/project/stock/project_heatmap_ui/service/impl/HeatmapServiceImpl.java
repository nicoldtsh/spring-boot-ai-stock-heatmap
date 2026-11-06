package com.project.stock.project_heatmap_ui.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_heatmap_ui.model.dto.HeatmapResponse;
import com.project.stock.project_heatmap_ui.service.HeatmapService;

@Service
public class HeatmapServiceImpl implements HeatmapService {

  private final RestTemplate restTemplate;

  public HeatmapServiceImpl(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  @Value(value = "${stock-data.base-url}")
  private String stockDateBaseUrl;

  @Override
  public HeatmapResponse getHeatmapData() {
    String url = stockDateBaseUrl + "/heatmap";
    return this.restTemplate.getForObject(url, HeatmapResponse.class);
  }
}
