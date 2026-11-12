package com.project.stock.project_stock_data.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_stock_data.dto.ProfileCacheDTO;
import com.project.stock.project_stock_data.entity.StockEntity;
import com.project.stock.project_stock_data.entity.StockProfileEntity;
import com.project.stock.project_stock_data.model.mapper.StockProfileEntityMapper;
import com.project.stock.project_stock_data.repository.StockProfileRepository;
import com.project.stock.project_stock_data.repository.StockRepository;
import com.project.stock.project_stock_data.service.ProfileUpdateService;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Service
public class ProfileUpdateServiceImpl implements ProfileUpdateService {

  private final RestTemplate restTemplate;
  private final StockRepository stockRepository;
  private final StockProfileRepository stockProfileRepository;
  private final StockProfileEntityMapper entityMapper;
  private final StringRedisTemplate redisTemplate;
  private final ObjectMapper objectMapper;


  @Value(value = "${data-provider.base-url}")
  private String dataProviderBaseUrl;


  @Value(value = "${data-provider.path.profile}")
  private String profilePath;

  private static final String PROFILE_KEY_PREFIX = "profile:";

  public ProfileUpdateServiceImpl(RestTemplate restTemplate,
      StockRepository stockRepository,
      StockProfileRepository stockProfileRepository,
      StockProfileEntityMapper entityMapper, StringRedisTemplate redisTemplate,
      ObjectMapper objectMapper) {
    this.restTemplate = restTemplate;
    this.stockRepository = stockRepository;
    this.stockProfileRepository = stockProfileRepository;
    this.entityMapper = entityMapper;
    this.redisTemplate = redisTemplate;
    this.objectMapper = objectMapper;
  }

  @Override
  public void updateProfile(String symbol) {
    try {
      String url = dataProviderBaseUrl + profilePath + "/" + symbol;

      ProfileCacheDTO profilecaCheDTO =
          restTemplate.getForObject(url, ProfileCacheDTO.class);

      if (profilecaCheDTO == null) {
        log.warn("No profile returned for {}", symbol);
        return;
      }

      StockEntity stock = stockRepository.findBySymbol(symbol).orElseThrow(
          () -> new RuntimeException("Stock not found: " + symbol));

      StockProfileEntity profile = stock.getStockProfileEntity();
      if (profile == null) {
        profile = this.entityMapper.map(profilecaCheDTO, stock);
      } else {
        this.entityMapper.updateEntity(profile, profilecaCheDTO);
      }

      stockProfileRepository.save(profile);

      String key = PROFILE_KEY_PREFIX + symbol;
      String json = objectMapper.writeValueAsString(profilecaCheDTO);
      redisTemplate.opsForValue().set(key, json);

      log.info("Updated profile for {}", symbol);
    } catch (Exception e) {
      log.error("Failed to update profile for {}: {}", symbol, e.getMessage());
    }
  }

  @Override
  public void updateAllProfiles() {
    List<StockEntity> stocks = stockRepository.findAll();
    log.info("Starting daily profile update for {} stocks", stocks.size());
    for (StockEntity stock : stocks) {
      updateProfile(stock.getSymbol());
      try {
        Thread.sleep(1100);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        break;
      }
    }
    log.info("Daily profile update completed");
  }

  @Override
  public ProfileCacheDTO getProfile(String symbol) {
    String key = PROFILE_KEY_PREFIX + symbol;
    String json = this.redisTemplate.opsForValue().get(key);
    if (json == null) {
      return null;
    }

    try {
      return this.objectMapper.readValue(json, ProfileCacheDTO.class);
    } catch (Exception e) {
      log.error("Failed to deserialize profile for {}", symbol, e);
      return null;
    }
  }

}


