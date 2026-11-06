package com.project.stock.project_data_provider.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NewsResponse {
  private String category;
  private Long datetime;
  private String headline;
  private Long id;
  private String image;
  private String related;
  private String source;
  private String summary;
  private String url;
}
