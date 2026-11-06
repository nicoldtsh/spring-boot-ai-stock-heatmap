package com.project.stock.project_stock_data.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import com.project.stock.project_stock_data.dto.OhlcDTO;

@RequestMapping("/api/v1")
public interface OhlcOperation {

  @GetMapping("/ohlc/{symbol}")
  List<OhlcDTO> getOhlc(@PathVariable String symbol);
}


