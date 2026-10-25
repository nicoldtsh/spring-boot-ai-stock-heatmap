package com.project.stock.project_stock_data.service;

import com.project.stock.project_stock_data.dto.QuoteCacheDTO;

public interface QuoteCacheService {

  void refreshQuote(String symbol);

  QuoteCacheDTO getQuote(String symbol);
  
}
