package com.project.stock.project_stock_data.entity;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "stock_ohlc_data",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"stock_id", "trade_date"})})

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StockOhlcDataEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "trade_date")
  private LocalDate tradeDate;

  private Double open;
  private Double high;
  private Double low;
  private Double close;
  private Long volume;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "stock_id", nullable = false)
  @Setter
  private StockEntity stock;
}
