package com.project.stock.project_heatmap_ui.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NewsItemResponse {
  private String headline;
  private String summary;
  private String source;
  private String url;
  private Long datetime;
  private String image;

  private String sentiment;
}
