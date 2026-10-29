package com.project.stock.project_stock_data.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProfileCacheDTO {

  @Setter
  private String symbol;
  private String name;
  private String industry;
  private Double marketCap;
  private String logo;
  private Double shareOutstanding;
  private String country;
  private String currency;
  private String exchange;
  private String ipoDate;
  private String phone;
  private String website;
}
