package com.project.stock.project_stock_data.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class QuoteCacheDTO {

  @Setter
  private String symbol;
  private Double currentPrice;
  private Double changePercent;
  private Long timestamp;
}
