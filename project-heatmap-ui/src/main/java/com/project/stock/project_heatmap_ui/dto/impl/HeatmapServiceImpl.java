package com.project.stock.project_heatmap_ui.dto.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_heatmap_ui.dto.HeatmapDataDTO;
import com.project.stock.project_heatmap_ui.dto.HeatmapService;

@Service
public class HeatmapServiceImpl implements HeatmapService {

  private final RestTemplate restTemplate;

  public HeatmapServiceImpl(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  @Value(value = "${stock-data.base-url}")
  private String stockDateBaseUrl;

  @Override
  public List<HeatmapDataDTO> getHeatmapData() {
    String url = stockDateBaseUrl + "/heatmap";
    return this.restTemplate
        .exchange(url, HttpMethod.GET, null,
            new ParameterizedTypeReference<List<HeatmapDataDTO>>() {})
        .getBody();

  }
}
