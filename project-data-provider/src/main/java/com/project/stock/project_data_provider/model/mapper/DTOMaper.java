package com.project.stock.project_data_provider.model.mapper;

import org.springframework.stereotype.Component;
import com.project.stock.project_data_provider.dto.QuoteDTO;
import com.project.stock.project_data_provider.model.dto.QuoteResponse;

@Component
public class DTOMaper {

  public QuoteDTO map(QuoteResponse response, String symbol) {
    return QuoteDTO.builder() //
        .symbol(symbol) //
        .currentPrice(response.getCurrentPrice()) //
        .change(response.getChange()) //
        .changePercent(response.getChangePercent()) //
        .highPrice(response.getHighPrice()) //
        .lowPrice(response.getLowPrice()) //
        .openPrice(response.getOpenPrice()) //
        .previousClosePrice(response.getPreviousClosePrice()) //
        .timestamp(response.getTimestamp()) //
        .build();
  }
}
