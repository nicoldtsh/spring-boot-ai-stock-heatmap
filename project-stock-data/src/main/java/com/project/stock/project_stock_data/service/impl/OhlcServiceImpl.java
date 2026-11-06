package com.project.stock.project_stock_data.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.project.stock.project_stock_data.dto.OhlcDTO;
import com.project.stock.project_stock_data.model.mapper.DTOMapper;
import com.project.stock.project_stock_data.repository.StockOhlcDataRepository;
import com.project.stock.project_stock_data.service.OhlcService;

@Service
public class OhlcServiceImpl implements OhlcService {

  private final StockOhlcDataRepository stockOhlcDataRepository;
  private final DTOMapper dtoMapper;

  public OhlcServiceImpl(StockOhlcDataRepository stockOhlcDataRepository,
      DTOMapper dtoMapper) {
    this.stockOhlcDataRepository = stockOhlcDataRepository;
    this.dtoMapper = dtoMapper;
  }

  @Override
  public List<OhlcDTO> getOhlcBySymbol(String symbol) {
    return stockOhlcDataRepository
        .findByStock_SymbolOrderByTradeDateDesc(symbol).stream()
        .map(entity -> dtoMapper.map(entity)).collect(Collectors.toList());
  }
}
