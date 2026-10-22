package com.project.stock.project_data_provider.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import com.project.stock.project_data_provider.dto.ProfileDTO;
import com.project.stock.project_data_provider.model.dto.ProfileResponse;
import com.project.stock.project_data_provider.model.mapper.DTOMapper;
import com.project.stock.project_data_provider.service.ProfileService;

@Service
public class ProfileServiceImpl implements ProfileService {
  private final DTOMapper dtoMapper;
  private final RestTemplate restTemplate;

  @Value(value = "${finnhub.base-url}")
  String baseUrl;

  @Value(value = "${finnhub.path.profile}")
  String profilePath;

  @Value(value = "${finnhub.api-key}")
  String apiKey;

  public ProfileServiceImpl(RestTemplate restTemplate, 
    DTOMapper dtoMapper) {
    this.restTemplate = restTemplate;
    this.dtoMapper = dtoMapper;
  }

  @Override
  public ProfileDTO getProfile(String symbol) {
    String url = UriComponentsBuilder //
      .fromUriString(baseUrl) //
      .path(profilePath) //
      .queryParam("symbol", symbol) //
      .queryParam("token", apiKey) //
      .build().toUriString();

    ProfileResponse response = this.restTemplate.getForObject(url, ProfileResponse.class);

    if(response == null) {
      throw new RuntimeException("Failed to fetch profile for symbol: " + symbol);
    }

    return this.dtoMapper.map(response, symbol);
  }
}
