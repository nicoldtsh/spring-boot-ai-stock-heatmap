package com.project.stock.project_stock_data.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class QuoteCacheDTO {

  private String symbol;
  private Double currentPrice;
  private Double changePercent;
}
