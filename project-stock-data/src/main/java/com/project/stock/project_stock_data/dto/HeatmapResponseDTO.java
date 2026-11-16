package com.project.stock.project_stock_data.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HeatmapResponseDTO {
  private List<HeatmapItemDTO> data;
  private int total;
  private String lastUpdated;
}
