package com.project.stock.project_heatmap_ui.model.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HeatmapResponse {
  private List<HeatmapItemResponse> data;
  private int total;
}
