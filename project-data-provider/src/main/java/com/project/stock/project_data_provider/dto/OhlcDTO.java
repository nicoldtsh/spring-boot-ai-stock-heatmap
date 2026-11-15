package com.project.stock.project_data_provider.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OhlcDTO {

  private LocalDate tradeDate;
  private Double open;
  private Double high;
  private Double low;
  private Double close;
  private Long volume;
}
