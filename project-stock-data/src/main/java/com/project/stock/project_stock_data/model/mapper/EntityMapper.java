package com.project.stock.project_stock_data.model.mapper;

import org.springframework.stereotype.Component;
import com.project.stock.project_stock_data.dto.OhlcDTO;
import com.project.stock.project_stock_data.entity.StockEntity;
import com.project.stock.project_stock_data.entity.StockOhlcDataEntity;

@Component
public class EntityMapper {
  public StockOhlcDataEntity map(StockEntity stock, OhlcDTO dto) {

    return StockOhlcDataEntity.builder() //
        .stock(stock) //
        .tradeDate(dto.getTradeDate()) //
        .open(dto.getOpen()) //
        .low(dto.getLow()) //
        .volume(dto.getVolume()) //
        .build();
  }
}
