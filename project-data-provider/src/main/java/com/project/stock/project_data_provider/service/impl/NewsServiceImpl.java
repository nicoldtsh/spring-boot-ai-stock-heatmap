package com.project.stock.project_data_provider.service.impl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import com.project.stock.project_data_provider.dto.NewsDTO;
import com.project.stock.project_data_provider.model.dto.NewsResponse;
import com.project.stock.project_data_provider.model.mapper.DTOMapper;
import com.project.stock.project_data_provider.service.NewsService;

@Service
public class NewsServiceImpl implements NewsService {

  private final RestTemplate restTemplate;
  private final DTOMapper dtoMapper;

  @Value("${finnhub.base-url}")
  private String baseUrl;

  @Value("${finnhub.path.news}")
  private String newsPath;

  @Value("${finnhub.api-key}")
  private String apiKey;

  public NewsServiceImpl(RestTemplate restTemplate, DTOMapper dtoMapper) {
    this.restTemplate = restTemplate;
    this.dtoMapper = dtoMapper;
  }

  @Override
  public List<NewsDTO> getCompanyNews(String symbol) {
    LocalDate to = LocalDate.now();
    LocalDate from = to.minusDays(7);

    String url = UriComponentsBuilder //
        .fromUriString(baseUrl) //
        .path(newsPath) //
        .queryParam("symbol", symbol) //
        .queryParam("from", from.format(DateTimeFormatter.ISO_LOCAL_DATE)) //
        .queryParam("to", to.format(DateTimeFormatter.ISO_LOCAL_DATE)) //
        .queryParam("token", apiKey) //
        .build() //
        .toUriString();

    List<NewsResponse> responses = this.restTemplate.exchange(url, //
        HttpMethod.GET, //
        null, //
        new ParameterizedTypeReference<List<NewsResponse>>() {}) //
        .getBody();

    if (responses == null || responses.isEmpty()) {
      return Collections.emptyList();
    }

    return responses.stream() //
        .limit(5)
        .map(this.dtoMapper::map) //
        .collect(Collectors.toList());

  }
}
