package com.project.stock.project_data_provider.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
public class ProfileResponse {
    private String country;
    private String currency;
    private String exchange;
    private String name;
    private String ticker;

    @JsonProperty("ipo")
    private String ipoDate;

    @JsonProperty("marketCapitalization")
    private Double marketCapitalization;

    @JsonProperty("shareOutstanding")
    private Double shareOutstanding;

    private String logo;
    private String phone;
    private String weburl;

    @JsonProperty("finnhubIndustry")
    private String finnhubIndustry;
}
