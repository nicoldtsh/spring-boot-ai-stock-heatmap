package com.project.stock.project_stock_data.controller.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import com.project.stock.project_stock_data.controller.HeatMapDataOperation;
import com.project.stock.project_stock_data.dto.HeatmapItemDTO;
import com.project.stock.project_stock_data.dto.HeatmapResponseDTO;
import com.project.stock.project_stock_data.dto.ProfileCacheDTO;
import com.project.stock.project_stock_data.dto.QuoteCacheDTO;
import com.project.stock.project_stock_data.entity.StockEntity;
import com.project.stock.project_stock_data.model.mapper.DTOMapper;
import com.project.stock.project_stock_data.repository.StockRepository;
import com.project.stock.project_stock_data.service.ProfileUpdateService;
import com.project.stock.project_stock_data.service.QuoteCacheService;

@RestController
public class HeatmapDataController implements HeatMapDataOperation {

  private final StockRepository stockRepository;
  private final QuoteCacheService quoteCacheService;
  private final ProfileUpdateService profileUpdateService;
  private final DTOMapper dtoMapper;

  public HeatmapDataController(StockRepository stockRepository,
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

    for (StockEntity stock : stocks) {
      String symbol = stock.getSymbol();
      QuoteCacheDTO quote = this.quoteCacheService.getQuote(symbol);
      ProfileCacheDTO profile = this.profileUpdateService.getProfile(symbol);

      HeatmapItemDTO dto = this.dtoMapper.map(stock, quote, profile);

      result.add(dto);
    }

    return this.dtoMapper.map(result);
  }
}
