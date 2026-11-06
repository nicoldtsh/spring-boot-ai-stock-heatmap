package com.project.stock.project_heatmap_ui.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_heatmap_ui.model.dto.OhlcResponse;
import com.project.stock.project_heatmap_ui.service.OhlcService;

@Service
public class OhlcServiceImpl implements OhlcService {


  private final RestTemplate restTemplate;

  @Value(value = "${stock-data.base-url}")
  private String stockDataBaseUrl;

  public OhlcServiceImpl(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  @Override
  public List<OhlcResponse> getOhlc(String symbol) {
    String url = stockDataBaseUrl + "/ohlc/" + symbol;

    return restTemplate.exchange(url, HttpMethod.GET, null,
        new ParameterizedTypeReference<List<OhlcResponse>>() {}).getBody();
  }
}
