package com.project.stock.project_stock_data.service.impl;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_stock_data.entity.StockEntity;
import com.project.stock.project_stock_data.model.mapper.StockOhlcDataEntityMapper;
import com.project.stock.project_stock_data.repository.StockOhlcDataRepository;
import com.project.stock.project_stock_data.repository.StockRepository;
import com.project.stock.project_stock_data.service.OhlcUpdateService;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Service
public class OhlcUpdateServiceImpl implements OhlcUpdateService {

  private final RestTemplate restTemplate;
  private final StockRepository stockRepository;
  private final StockOhlcDataRepository stockOhlcDataRepository;
  private final ObjectMapper objectMapper;
  private final StockOhlcDataEntityMapper entityMapper;

  public OhlcUpdateServiceImpl(RestTemplate restTemplate,
      StockRepository stockRepository,
      StockOhlcDataRepository stockOhlcDataRepository,
      ObjectMapper objectMapper, StockOhlcDataEntityMapper entityMapper) {
    this.restTemplate = restTemplate;
    this.stockRepository = stockRepository;
    this.stockOhlcDataRepository = stockOhlcDataRepository;
    this.objectMapper = objectMapper;
    this.entityMapper = entityMapper;
  }
  
  @Override
  public void updateOhlc(String symbol) {
    try {
      StockEntity stock = this.stockRepository.findBySymbol(symbol).orElseThrow(
          () -> new RuntimeException("Stock not found: " + symbol));

      long period2 = Instant.now().getEpochSecond();
      long period1 = period2 - (10L * 24 * 60 * 60);

      String url = String.format(
          "https://query1.finance.yahoo.com/v8/finance/chart/%s?period1=%d&period2=%d&interval=1d&events=history",
          symbol, period1, period2);

      HttpHeaders headers = new HttpHeaders();
      headers.set("User-Agent", "Mozilla/5.0");

      HttpEntity<String> entity = new HttpEntity<>(headers);
      ResponseEntity<String> response =
          restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
      String json = response.getBody();


      // String json = this.restTemplate.getForObject(url, String.class);

      if (json == null) {
        log.warn("No OHLC data returned for {}", symbol);
        return;
      }

      JsonNode root = this.objectMapper.readTree(json);
      JsonNode result = root.path("chart").path("result").get(0);
      if (result == null || result.isMissingNode()) {
        log.warn("Invalid Yahoo response for {}", symbol);
        return;
      }

      JsonNode timestamps = result.path("timestamp");
      JsonNode quote = result.path("indicators").path("quote").get(0);

      int inserted = 0;

      for (int i = 0; i < timestamps.size(); i++) {
        long ts = timestamps.get(i).asLong();
        LocalDate tradeDate =
            Instant.ofEpochSecond(ts).atZone(ZoneOffset.UTC).toLocalDate();

        if (this.stockOhlcDataRepository
            .findByStock_IdAndTradeDate(stock.getId(), tradeDate).isPresent()) {
          continue;
        }

        JsonNode openNode = quote.path("open").get(i);
        JsonNode highNode = quote.path("high").get(i);
        JsonNode lowNode = quote.path("low").get(i);
        JsonNode closeNode = quote.path("close").get(i);

        if (isValide(openNode) || isValide(highNode) || isValide(lowNode)
            || isValide(closeNode)) {
          continue;
        }

        this.stockOhlcDataRepository
            .save(this.entityMapper.map(stock, tradeDate, quote, i));
        inserted++;
      }

      log.info("Updated OHLC for {}: inserted {} new records", symbol,
          inserted);
    } catch (Exception e) {
      log.error("Failed to update OHLC for {}: {}", symbol, e.getMessage());
    }
  }

  private boolean isValide(JsonNode node) {
    return node.isNull() || node == null;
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
    log.info("Daily OHLC uodate completed");

  }

}
