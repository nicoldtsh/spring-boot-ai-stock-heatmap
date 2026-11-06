package com.project.stock.project_stock_data.controller.impl;

import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import com.project.stock.project_stock_data.controller.OhlcOperation;
import com.project.stock.project_stock_data.dto.OhlcDTO;
import com.project.stock.project_stock_data.service.OhlcService;

@RestController
public class OhlcController implements OhlcOperation {
  private final OhlcService ohlcService;

  public OhlcController(OhlcService ohlcService) {
    this.ohlcService = ohlcService;
  }

  @Override
  public List<OhlcDTO> getOhlc(String symbol) {
    return ohlcService.getOhlcBySymbol(symbol);
  }
}
