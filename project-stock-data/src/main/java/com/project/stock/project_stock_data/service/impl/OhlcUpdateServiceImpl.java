package com.project.stock.project_stock_data.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_stock_data.dto.OhlcDTO;
import com.project.stock.project_stock_data.entity.StockEntity;
import com.project.stock.project_stock_data.model.mapper.EntityMapper;
import com.project.stock.project_stock_data.repository.StockOhlcDataRepository;
import com.project.stock.project_stock_data.repository.StockRepository;
import com.project.stock.project_stock_data.service.OhlcUpdateService;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Service
public class OhlcUpdateServiceImpl implements OhlcUpdateService {

  private final RestTemplate restTemplate;
  private final StockRepository stockRepository;
  private final StockOhlcDataRepository stockOhlcDataRepository;
  private final EntityMapper entityMapper;

  public OhlcUpdateServiceImpl(RestTemplate restTemplate,
      StockRepository stockRepository,
      StockOhlcDataRepository stockOhlcDataRepository,
      ObjectMapper objectMapper, EntityMapper entityMapper) {
    this.restTemplate = restTemplate;
    this.stockRepository = stockRepository;
    this.stockOhlcDataRepository = stockOhlcDataRepository;
    this.entityMapper = entityMapper;
  }

  @Value("${data-provider.base-url}")
  private String dataProviderBaseUrl;


  @Override
  public void updateOhlc(String symbol) {
    try {
      StockEntity stock = this.stockRepository.findBySymbol(symbol).orElseThrow(
          () -> new RuntimeException("Stock not found: " + symbol));

      String url = dataProviderBaseUrl + "/ohlc/" + symbol;

      List<OhlcDTO> ohlcList = restTemplate.exchange(url, HttpMethod.GET, null,
          new ParameterizedTypeReference<List<OhlcDTO>>() {}).getBody();

      if (ohlcList == null || ohlcList.isEmpty()) {
        log.warn("No OHLC data returned for {}", symbol);
        return;
      }

      int inserted = 0;
      for (OhlcDTO dto : ohlcList) {
        if (stockOhlcDataRepository
            .findByStock_IdAndTradeDate(stock.getId(), dto.getTradeDate())
            .isPresent()) {
          continue;
        }

        this.stockOhlcDataRepository.save(this.entityMapper.map(stock, dto));
        inserted++;
      }

      log.info("Updated OHLC for {}: inserted {} new records", symbol,
          inserted);
    } catch (Exception e) {
      log.error("Failed to update OHLC for {}: {}", symbol, e.getMessage());
    }
  }


  @Override
  public void updateAllOhlc() {
    List<StockEntity> stocks = this.stockRepository.findAll();
    log.info("Starting daily OHLC update for {} stocks", stocks.size());
    for (StockEntity stock : stocks) {
      updateOhlc(stock.getSymbol());
      try {
        Thread.sleep(2000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        break;
      }
    }
    log.info("Daily OHLC update completed");

  }

}
