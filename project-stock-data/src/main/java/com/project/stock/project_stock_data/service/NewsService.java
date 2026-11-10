package com.project.stock.project_stock_data.service;

import java.util.List;
import com.project.stock.project_stock_data.dto.NewsItemDTO;

public interface NewsService {
  List<NewsItemDTO> getNews(String symbol);
}
