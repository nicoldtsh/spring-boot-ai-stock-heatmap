package com.project.stock.project_stock_data.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import com.project.stock.project_stock_data.dto.NewsAnalysisDTO;

@RequestMapping("/api/v1")
public interface NewsOperation {

  @GetMapping(value = "/news/{symbol}")
  NewsAnalysisDTO getNews(@PathVariable String symbol);
}
