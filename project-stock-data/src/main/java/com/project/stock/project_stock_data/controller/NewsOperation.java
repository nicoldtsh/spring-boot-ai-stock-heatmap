package com.project.stock.project_stock_data.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import com.project.stock.project_stock_data.dto.NewsItemDTO;

@RequestMapping ("/api/v1")
public interface  NewsOperation {
  
  @GetMapping (value = "/news/{symbol}")
  List<NewsItemDTO> getNews(@PathVariable String symbol);
}
