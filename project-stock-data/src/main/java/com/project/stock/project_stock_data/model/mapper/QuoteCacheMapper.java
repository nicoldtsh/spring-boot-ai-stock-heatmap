package com.project.stock.project_stock_data.model.mapper;

import org.springframework.stereotype.Component;
import com.project.stock.project_stock_data.dto.QuoteCacheDTO;
import com.project.stock.project_stock_data.model.dto.QuoteCacheResponse;

@Component
public class QuoteCacheMapper {
  public QuoteCacheDTO map(QuoteCacheResponse response, String symbol) {
    if (response == null) {
      return null;
    }
    return QuoteCacheDTO.builder() //
        .symbol(symbol) //
        .currentPrice(response.getCurrentPrice()) //
        .changePercent(response.getChangePercent()) //
        .build();
  }
}
