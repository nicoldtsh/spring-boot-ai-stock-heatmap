package com.project.stock.project_stock_data.service.impl;

import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_stock_data.dto.NewsAnalysisDTO;
import com.project.stock.project_stock_data.dto.NewsItemDTO;
import com.project.stock.project_stock_data.dto.QuoteCacheDTO;
import com.project.stock.project_stock_data.model.mapper.DTOMapper;
import com.project.stock.project_stock_data.service.NewsService;
import com.project.stock.project_stock_data.service.OllamaService;
import com.project.stock.project_stock_data.service.QuoteCacheService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class NewsServiceImpl implements NewsService {

  private final RestTemplate restTemplate;
  private final OllamaService ollamaService;
  private final QuoteCacheService quoteCacheService;
  private final DTOMapper dtoMapper;

  @Value(value = "${data-provider.base-url}")
  private String dataProviderBaseUrl;

  @Value(value = "${data-provider.path.news}")
  private String newsPath;

  public NewsServiceImpl(RestTemplate restTemplate, OllamaService ollamaService,
      QuoteCacheService quoteCacheService, DTOMapper dtoMapper) {
    this.restTemplate = restTemplate;
    this.ollamaService = ollamaService;
    this.quoteCacheService = quoteCacheService;
    this.dtoMapper = dtoMapper;
  }

  @Override
  public NewsAnalysisDTO getCompanyNewsAnalysis(String symbol) {
    try {
      String url = dataProviderBaseUrl + newsPath + "/" + symbol;
      List<NewsItemDTO> newsList = this.restTemplate.exchange( //
          url, //
          HttpMethod.GET, //
          null, new ParameterizedTypeReference<List<NewsItemDTO>>() {}) //
          .getBody();

      newsList = newsList != null ? newsList : Collections.emptyList();

      QuoteCacheDTO quote = quoteCacheService.getQuote(symbol);
      Double recentChange = quote != null ? quote.getChangePercent() : null;

      return this.ollamaService.analyzeNews(newsList, recentChange);

    } catch (Exception e) {
      log.error("Failed to get news for {}: {}", symbol, e.getMessage());
      return this.dtoMapper.map(Collections.emptyList(), null, null,
          "Unable to fetch news.");
    }


  }
}
