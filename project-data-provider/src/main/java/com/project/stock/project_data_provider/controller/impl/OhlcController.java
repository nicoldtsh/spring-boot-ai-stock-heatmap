package com.project.stock.project_data_provider.controller.impl;

import java.time.LocalDate;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import com.project.stock.project_data_provider.controller.OhlcOperation;
import com.project.stock.project_data_provider.dto.OhlcDTO;
import com.project.stock.project_data_provider.service.OhlcService;

@RestController
public class OhlcController implements OhlcOperation {

  private final OhlcService ohlcService;

  public OhlcController(OhlcService ohlcService) {
    this.ohlcService = ohlcService;
  }

  @Override
  public List<OhlcDTO> getRecentOhlc(String symbol, LocalDate from) {
    return this.ohlcService.getRecentOhlc(symbol, from);
  }
}
