package com.project.stock.project_stock_data.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_stock_data.dto.QuoteCacheDTO;
import com.project.stock.project_stock_data.service.QuoteCacheService;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Service
public class QuoteCacheServiceImpl implements QuoteCacheService {
  private final RestTemplate restTemplate;
  private final StringRedisTemplate redisTemplate;
  private ObjectMapper objectMapper;

  private static final String QUOTE_KEY_PREFIX = "quote:";


  public QuoteCacheServiceImpl(RestTemplate restTemplate,
      StringRedisTemplate redisTemplate, ObjectMapper objectMapper) {
    this.restTemplate = restTemplate;
    this.redisTemplate = redisTemplate;
    this.objectMapper = objectMapper;
  }

  @Value(value = "${data-provider.base-url}")
  private String dataProviderBaseUrl;

  @Value(value = "${data-provider.path.quote}")
  private String quotePath;


  @Override
  public void refreshQuote(String symbol) {
    try {
      String url = dataProviderBaseUrl + quotePath + "/" + symbol;
      QuoteCacheDTO quoteCacheDTO =
          this.restTemplate.getForObject(url, QuoteCacheDTO.class);

      if (quoteCacheDTO == null) {
        log.warn("No quote returned for {}", symbol);
        return;
      }

      quoteCacheDTO.setSymbol(symbol);

      String key = QUOTE_KEY_PREFIX + symbol;
      String json = this.objectMapper.writeValueAsString(quoteCacheDTO);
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
