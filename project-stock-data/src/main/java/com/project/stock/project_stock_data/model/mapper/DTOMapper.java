package com.project.stock.project_stock_data.model.mapper;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.stereotype.Component;
import com.project.stock.project_stock_data.dto.HeatmapItemDTO;
import com.project.stock.project_stock_data.dto.HeatmapResponseDTO;
import com.project.stock.project_stock_data.dto.NewsAnalysisDTO;
import com.project.stock.project_stock_data.dto.NewsItemDTO;
import com.project.stock.project_stock_data.dto.OhlcDTO;
import com.project.stock.project_stock_data.dto.ProfileCacheDTO;
import com.project.stock.project_stock_data.dto.QuoteCacheDTO;
import com.project.stock.project_stock_data.entity.StockEntity;
import com.project.stock.project_stock_data.entity.StockOhlcDataEntity;

@Component
public class DTOMapper {

  private static final DateTimeFormatter LAST_UPDATED_FORMATTER =
      DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
          .withZone(ZoneId.of("Asia/Hong_Kong"));



  public NewsAnalysisDTO map(List<NewsItemDTO> newsList, String prediction,
      Double confidence, String explanation) {
    return NewsAnalysisDTO.builder() //
        .newsList(newsList) //
        .overallPrediction(prediction) //
        .confidence(confidence) //
        .explanation(explanation) //
        .build();
  }

  public OhlcDTO map(StockOhlcDataEntity entity) {
    return OhlcDTO.builder() //
        .tradeDate(entity.getTradeDate()).open(entity.getOpen())
        .high(entity.getHigh()).low(entity.getLow()).close(entity.getClose())
        .volume(entity.getVolume()).build();
  }


  public HeatmapResponseDTO map(List<HeatmapItemDTO> dtos, String lastUpdated) {
    return HeatmapResponseDTO.builder() //
        .data(dtos) //
        .total(dtos.size()) //
        .lastUpdated(lastUpdated) //
        .build();
  }

  public HeatmapItemDTO map(StockEntity stock, QuoteCacheDTO quote,
      ProfileCacheDTO profile) {

    String lastUpdated = null;
    if (quote != null && quote.getTimestamp() != null) {
      lastUpdated = LAST_UPDATED_FORMATTER
          .format(Instant.ofEpochSecond(quote.getTimestamp()));
    }



    return HeatmapItemDTO.builder() //
        .symbol(stock.getSymbol()).name(stock.getName()) //
        .sector(stock.getSector()).subIndustry(stock.getSubIndustry()) //
        .marketCap(profile != null ? profile.getMarketCap() : null) //
        .logo(profile != null ? profile.getLogo() : null) //
        .currentPrice(quote != null ? quote.getCurrentPrice() : null) //
        .changePercent(quote != null ? quote.getChangePercent() : null) //
        .lastUpdated(lastUpdated) //
        .build();
  }

}
