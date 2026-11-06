package com.project.stock.project_data_provider.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class NewsDTO {
  private Long datetime;
  private String headline;
  private String image;
  private String source;
  private String summary;
  private String url;
}
