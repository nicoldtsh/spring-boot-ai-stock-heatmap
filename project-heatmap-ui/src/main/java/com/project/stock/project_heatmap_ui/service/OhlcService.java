package com.project.stock.project_heatmap_ui.service;

import java.util.List;
import com.project.stock.project_heatmap_ui.model.dto.OhlcResponse;

public interface OhlcService {
  List<OhlcResponse> getOhlc(String symbol);
}
