package com.project.stock.project_stock_data.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NewsItemDTO {

  private String headline;
  private String summary;
  private String source;
  private String url;
  private Long datetime;
  private String image;
}
