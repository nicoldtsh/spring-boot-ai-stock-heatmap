package com.project.stock.project_data_provider.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
public class ProfileDTO {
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
