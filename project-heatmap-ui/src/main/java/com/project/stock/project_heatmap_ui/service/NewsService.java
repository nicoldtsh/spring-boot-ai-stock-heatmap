package com.project.stock.project_heatmap_ui.service;

import com.project.stock.project_heatmap_ui.model.dto.NewsAnalysisResponse;

public interface NewsService {
  NewsAnalysisResponse getNews(String symbol);
}
