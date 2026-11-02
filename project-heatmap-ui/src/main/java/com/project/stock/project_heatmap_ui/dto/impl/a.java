package com.project.stock.service.impl;

import com.project.stock.dto.HeatmapDataDTO;
import com.project.stock.service.HeatmapService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HeatmapServiceImpl implements HeatmapService {

    private final RestTemplate restTemplate;

    @Value("${stock-data.base-url}")
    private String stockDataBaseUrl;

    @Override
    public List<HeatmapDataDTO> getHeatmapData() {
        String url = stockDataBaseUrl + "/heatmap";
        return restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<HeatmapDataDTO>>() {}
        ).getBody();
    }
}
