package com.project.stock.project_stock_data.model.mapper;

import java.time.LocalDate;
import org.springframework.stereotype.Component;
import com.project.stock.project_stock_data.entity.StockEntity;
import com.project.stock.project_stock_data.entity.StockOhlcDataEntity;
import tools.jackson.databind.JsonNode;

@Component
public class StockOhlcDataEntityMapper {
  public StockOhlcDataEntity map(StockEntity stock, LocalDate tradeDate,
      JsonNode quote, int index) {
    JsonNode openNode = quote.path("open").get(index);
    JsonNode highNode = quote.path("high").get(index);
    JsonNode lowNode = quote.path("low").get(index);
    JsonNode closeNode = quote.path("close").get(index);
    JsonNode volumeNode = quote.path("volume").get(index);

    return StockOhlcDataEntity.builder().stock(stock).tradeDate(tradeDate)
        .open(openNode.asDouble()).high(highNode.asDouble())
        .low(lowNode.asDouble()).close(closeNode.asDouble())
        .volume(volumeNode == null || volumeNode.isNull() ? 0L
            : volumeNode.asLong())
        .build();
  }
}
