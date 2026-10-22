package com.project.stock.project_data_provider.controller.impl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.stock.project_data_provider.controller.QuoteControllerOperation;
import com.project.stock.project_data_provider.dto.QuoteDTO;
import com.project.stock.project_data_provider.service.QuoteService;

@RestController 
@RequestMapping("/api/v1")
public class QuoteController implements QuoteControllerOperation {
  private final QuoteService quoteService;

  public QuoteController(QuoteService quoteService) {
    this.quoteService = quoteService;
  }
  @Override
  public QuoteDTO getQuote(String symbol) {
    return this.quoteService.getQuote(symbol);
  }
}
