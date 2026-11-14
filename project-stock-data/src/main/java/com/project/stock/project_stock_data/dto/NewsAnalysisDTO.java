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
public class NewsAnalysisDTO {
  private List<NewsItemDTO> newsList;
  private String overallPrediction;
  private Double confidence;
  private String explanation;

  @Builder.Default
  private String disclaimer = "僅供參考，不構成投資建議";
}
