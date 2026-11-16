package com.project.stock.project_stock_data.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HeatmapItemDTO {
  private String symbol;
  private String name;
  private String sector;
  private String subIndustry;
  private Double marketCap;
  private String logo;
  private Double currentPrice;
  private Double changePercent;
  private String lastUpdated;
}
