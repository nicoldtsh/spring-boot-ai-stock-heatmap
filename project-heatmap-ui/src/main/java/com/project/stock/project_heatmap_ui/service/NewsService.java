package com.project.stock.project_heatmap_ui.service;

import java.util.List;
import com.project.stock.project_heatmap_ui.model.dto.NewsItemResponse;

public interface NewsService {
  List<NewsItemResponse> getCompanyNews(String symbol);
}
