package com.project.stock.project_data_provider.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.project.stock.project_data_provider.dto.QuoteDTO;

public interface QuoteControllerOperation {
  @GetMapping  (value = "/quote/{symbol}")
  QuoteDTO getQuote(@PathVariable String symbol);
}
