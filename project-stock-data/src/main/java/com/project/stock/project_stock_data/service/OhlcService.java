package com.project.stock.project_stock_data.service;

import java.util.List;
import com.project.stock.project_stock_data.dto.OhlcDTO;

public interface OhlcService {

  List<OhlcDTO> getOhlcBySymbol(String symbol);
}
