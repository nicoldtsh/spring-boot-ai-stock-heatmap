package com.project.stock.project_data_provider.service;

import java.util.List;
import com.project.stock.project_data_provider.dto.NewsDTO;

public interface  NewsService {
  List<NewsDTO> getCompanyNews(String symbol);
}