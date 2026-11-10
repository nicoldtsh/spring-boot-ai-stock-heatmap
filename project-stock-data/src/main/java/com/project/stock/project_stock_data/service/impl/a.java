package com.project.stock.service.impl;

import com.project.stock.dto.NewsItemDTO;
import com.project.stock.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final RestTemplate restTemplate;

    @Value("${data-provider.base-url}")
    private String dataProviderBaseUrl;

    @Override
    public List<NewsItemDTO> getCompanyNews(String symbol) {
        try {
            String url = dataProviderBaseUrl + "/news/" + symbol;
            List<NewsItemDTO> result = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<NewsItemDTO>>() {}
            ).getBody();
            return result != null ? result : Collections.emptyList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }
}
