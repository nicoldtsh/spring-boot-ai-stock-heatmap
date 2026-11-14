package com.project.stock.project_stock_data.service;

import com.project.stock.project_stock_data.dto.NewsAnalysisDTO;

public interface NewsService {
  NewsAnalysisDTO getCompanyNewsAnalysis(String symbol);
}

