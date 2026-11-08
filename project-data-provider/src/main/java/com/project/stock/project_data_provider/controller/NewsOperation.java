package com.project.stock.project_data_provider.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.project.stock.project_data_provider.dto.NewsDTO;

public interface NewsOperation {
  @GetMapping("/news/{symbol}")
  List<NewsDTO> getCompanyNews(@PathVariable String symbol);
}
