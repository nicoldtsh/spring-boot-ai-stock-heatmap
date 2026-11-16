package com.project.stock.project_data_provider.controller;

import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.project.stock.project_data_provider.dto.OhlcDTO;

@RequestMapping("/api/v1")
public interface OhlcOperation {

  @GetMapping("/ohlc/{symbol}")
  List<OhlcDTO> getRecentOhlc(@PathVariable String symbol, 
    @RequestParam (required = false) @DateTimeFormat (iso = DateTimeFormat.ISO.DATE) LocalDate from);
}
