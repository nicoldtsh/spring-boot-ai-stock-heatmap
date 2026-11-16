package com.project.stock.project_stock_data.service.impl;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.project.stock.project_stock_data.dto.HeatmapItemDTO;
import com.project.stock.project_stock_data.dto.HeatmapResponseDTO;
import com.project.stock.project_stock_data.dto.ProfileCacheDTO;
import com.project.stock.project_stock_data.dto.QuoteCacheDTO;
import com.project.stock.project_stock_data.entity.StockEntity;
import com.project.stock.project_stock_data.model.mapper.DTOMapper;
import com.project.stock.project_stock_data.repository.StockRepository;
import com.project.stock.project_stock_data.service.HeatmapDataService;
import com.project.stock.project_stock_data.service.ProfileUpdateService;
import com.project.stock.project_stock_data.service.QuoteCacheService;

@Service
public class HeatmapDataServiceImpl implements HeatmapDataService {
  private static final DateTimeFormatter LAST_UPDATED_FORMATTER =
      DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
          .withZone(ZoneId.of("Asia/Hong_Kong"));

  private final StockRepository stockRepository;
  private final QuoteCacheService quoteCacheService;
  private final ProfileUpdateService profileUpdateService;
  private final DTOMapper dtoMapper;

  public HeatmapDataServiceImpl(StockRepository stockRepository,
      QuoteCacheService quoteCacheService,
      ProfileUpdateService profileUpdateService, DTOMapper dtoMapper) {
    this.stockRepository = stockRepository;
    this.quoteCacheService = quoteCacheService;
    this.profileUpdateService = profileUpdateService;
    this.dtoMapper = dtoMapper;
  }

  @Override
  public HeatmapResponseDTO getHeatmapData() {
    List<StockEntity> stocks = this.stockRepository.findAll();
    List<HeatmapItemDTO> result = new ArrayList<>();
    Long latestTimestamp = null;


    for (StockEntity stock : stocks) {
      String symbol = stock.getSymbol();
      QuoteCacheDTO quote = this.quoteCacheService.getQuote(symbol);
      ProfileCacheDTO profile = this.profileUpdateService.getProfile(symbol);

      if (quote != null && quote.getTimestamp() != null) {
        if (latestTimestamp == null || quote.getTimestamp() > latestTimestamp) {
          latestTimestamp = quote.getTimestamp();
        }
      }



      HeatmapItemDTO dto = this.dtoMapper.map(stock, quote, profile);

      result.add(dto);
    }

    String lastUpdated = latestTimestamp != null
        ? LAST_UPDATED_FORMATTER.format(Instant.ofEpochSecond(latestTimestamp))
        : null;

    return this.dtoMapper.map(result, lastUpdated);

  }
}
