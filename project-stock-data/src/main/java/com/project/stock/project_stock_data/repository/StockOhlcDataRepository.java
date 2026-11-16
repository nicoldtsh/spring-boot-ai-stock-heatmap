package com.project.stock.project_stock_data.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.project.stock.project_stock_data.entity.StockOhlcDataEntity;

@Repository
public interface StockOhlcDataRepository
                extends JpaRepository<StockOhlcDataEntity, Long> {
        List<StockOhlcDataEntity> findByStock_SymbolOrderByTradeDateDesc(
                        String symbol);

        Optional<StockOhlcDataEntity> findByStock_IdAndTradeDate(Long stockId,
                        LocalDate tradeDate);


        @Query("SELECT MAX(o.tradeDate) FROM StockOhlcDataEntity o WHERE o.stock.id = :stockId")
        Optional<LocalDate> findLastestTradeDateByStockId(
                        @Param("stockId") Long stockId);
}
