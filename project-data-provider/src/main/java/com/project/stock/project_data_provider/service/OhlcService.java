package com.project.stock.project_data_provider.service;

import java.time.LocalDate;
import java.util.List;
import com.project.stock.project_data_provider.dto.OhlcDTO;

public interface OhlcService {
  List<OhlcDTO> getRecentOhlc(String symbol, LocalDate from);
}
