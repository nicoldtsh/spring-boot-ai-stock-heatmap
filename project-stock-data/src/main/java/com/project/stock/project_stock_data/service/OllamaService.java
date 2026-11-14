package com.project.stock.project_stock_data.service;

import java.util.List;
import com.project.stock.project_stock_data.dto.NewsAnalysisDTO;
import com.project.stock.project_stock_data.dto.NewsItemDTO;

public interface OllamaService {
  NewsAnalysisDTO analyzeNews(List<NewsItemDTO> newsList,
      Double recentChangePercent);
}
