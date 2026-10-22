package com.project.stock.project_data_provider.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import com.project.stock.project_data_provider.dto.QuoteDTO;
import com.project.stock.project_data_provider.model.dto.QuoteResponse;
import com.project.stock.project_data_provider.model.mapper.DTOMaper;
import com.project.stock.project_data_provider.service.QuoteService;

@Service
public class QuoteServiceImpl implements QuoteService {

  private final RestTemplate restTemplate;
  private final DTOMaper dtoMaper;

  @Value(value = "${finnhub.base-url}")
  String baseUrl;

  @Value(value = "${finnhub.path.quote}")
  String quotePath;

  @Value(value = "${finnhub.api-key}")
  String apiKey;

  public QuoteServiceImpl(RestTemplate restTemplate,
      DTOMaper dtoMaper
  ) {
    this.restTemplate = restTemplate;
    this.dtoMaper = dtoMaper;
  }

  @Override
  public QuoteDTO getQuote(String symbol) {
    String url = UriComponentsBuilder
      .fromUriString(baseUrl) //
      .path(quotePath) //
      .queryParam("symbol", symbol) //
      .queryParam("token", apiKey) //
      .build().toUriString();

    QuoteResponse response = this.restTemplate.getForObject(url, QuoteResponse.class);

    if(response == null) {
      throw new RuntimeException("Failed to fetch quote for symbol: " + symbol);
    }
    
    return this.dtoMaper.map(response, symbol);
  }
}
