package com.project.stock.project_data_provider.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter 
@Builder
@AllArgsConstructor 
@NoArgsConstructor  
public class QuoteDTO {
    private String symbol;
    private Double currentPrice;
    private Double change;
    private Double changePercent;
    private Double highPrice;
    private Double lowPrice;
    private Double openPrice;
    private Double previousClosePrice;
    private Long timestamp;
}
