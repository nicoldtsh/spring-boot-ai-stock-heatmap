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
      EntityMapper entityMapper) {
    this.restTemplate = restTemplate;
    this.stockRepository = stockRepository;
    this.stockOhlcDataRepository = stockOhlcDataRepository;
    this.entityMapper = entityMapper;
  }

  @Value("${data-provider.base-url}")
  private String dataProviderBaseUrl;


  @Override
  public void updateOhlc(String symbol) {

    StockEntity stock = this.stockRepository.findBySymbol(symbol)
        .orElseThrow(() -> new RuntimeException("Stock not found: " + symbol));

    String url = dataProviderBaseUrl + "/ohlc/" + symbol;

    List<OhlcDTO> ohlcList = restTemplate.exchange(url, HttpMethod.GET, null,
        new ParameterizedTypeReference<List<OhlcDTO>>() {}).getBody();

    if (ohlcList == null || ohlcList.isEmpty()) {
      log.warn("No OHLC data returned for {}", symbol);
      throw new RuntimeException("No OHLC data returned for " + symbol);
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

    log.info("Updated OHLC for {}: inserted {} new records", symbol, inserted);
  }


  @Override
  public void updateAllOhlc() {
    List<StockEntity> stocks = this.stockRepository.findAll();
    log.info("Starting daily OHLC update for {} stocks", stocks.size());

    int successCount = 0;
    int failureCount = 0;
    boolean interrupted = false;

    for (StockEntity stock : stocks) {
      try {
        updateOhlc(stock.getSymbol());
        successCount++;
      } catch (RuntimeException e) {
        log.error("Failed to update OHLC for {}: {}", stock.getSymbol(), e);
        failureCount++;
      }

      try {
        Thread.sleep(2000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        interrupted = true;
        break;
      }
    }

    if (interrupted) {
      log.warn(
          "Daily OHLC update interrupted. Success: {}, Failure: {}, Remaining: {}",
          successCount, failureCount,
          stocks.size() - successCount - failureCount);
    } else {
      log.info("Daily OHLC update completed. Success: {}, Failure: {}",
          successCount, failureCount);
    }


  }

}
