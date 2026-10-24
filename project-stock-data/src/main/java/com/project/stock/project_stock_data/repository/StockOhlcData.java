package com.project.stock.project_stock_data.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.project.stock.project_stock_data.entity.StockOhlcDataEntity;

@Repository
public interface StockOhlcData
    extends JpaRepository<StockOhlcDataEntity, Long> {
  List<StockOhlcData> findByStock_SymbolOrderByTradeDateDesc(String symbol);

  Optional<StockOhlcData> findByStock_IdAndTradeDate(Long stockId,
      LocalDate tradeDate);
}
