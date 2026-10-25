package com.project.stock.project_stock_data.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_stock_data.dto.QuoteCacheDTO;
import com.project.stock.project_stock_data.model.dto.QuoteCacheResponse;
import com.project.stock.project_stock_data.model.mapper.QuoteCacheMapper;
import com.project.stock.project_stock_data.service.QuoteCacheService;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Service
public class QuoteCacheServiceImpl implements QuoteCacheService {
  private final RestTemplate restTemplate;
  private final StringRedisTemplate redisTemplate;
  private final QuoteCacheMapper quoteCacheMapper;
  private ObjectMapper objectMapper;

  private static final String QUOTE_KEY_PREFIX = "quote:";


  public QuoteCacheServiceImpl(RestTemplate restTemplate,
      StringRedisTemplate redisTemplate, QuoteCacheMapper quoteCacheMapper,
      ObjectMapper objectMapper) {
    this.restTemplate = restTemplate;
    this.redisTemplate = redisTemplate;
    this.quoteCacheMapper = quoteCacheMapper;
    this.objectMapper = objectMapper;
  }

  @Value(value = "${data-provider.base-url}")
  private String dataProviderBaseUrl;


  @Override
  public void refreshQuote(String symbol) {
    try {
      String url = dataProviderBaseUrl + "/quote/" + symbol;
      QuoteCacheResponse response =
          this.restTemplate.getForObject(url, QuoteCacheResponse.class);

      if (response == null) {
        log.warn("No quote returned for {}", symbol);
        return;
      }

      QuoteCacheDTO cacheDTO = this.quoteCacheMapper.map(response, symbol);

      String key = QUOTE_KEY_PREFIX + symbol;
      String json = this.objectMapper.writeValueAsString(cacheDTO);
      redisTemplate.opsForValue().set(key, json);

      log.debug("Refreshed quote cache for {}", symbol);
    } catch (Exception e) {
      log.error("Failed to refresh quote for {}: {}", symbol, e.getMessage());
    }

  }


  @Override
  public QuoteCacheDTO getQuote(String symbol) {
    String key = QUOTE_KEY_PREFIX + symbol;
    String json = redisTemplate.opsForValue().get(key);
    if (json == null) {
      return null;
    }
    try {
      return this.objectMapper.readValue(json, QuoteCacheDTO.class);
    } catch (Exception e) {
      log.error("Failed to deserialize quote for {}", symbol, e);
      return null;
    }
  }
}
