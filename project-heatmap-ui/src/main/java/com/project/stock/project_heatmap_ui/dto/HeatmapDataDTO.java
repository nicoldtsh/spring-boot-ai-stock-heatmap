package com.project.stock.project_heatmap_ui.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HeatmapDataDTO {
  private String symbol;
  private String name;
  private String sector;
  private String subIndustry;
  private Double marketCap;
  private String logo;
  private Double currentPrice;
  private Double changePercent;
}
