package com.project.stock.project_stock_data.service.impl;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_stock_data.dto.NewsAnalysisDTO;
import com.project.stock.project_stock_data.dto.NewsItemDTO;
import com.project.stock.project_stock_data.model.mapper.DTOMapper;
import com.project.stock.project_stock_data.service.OllamaService;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Service
public class OllamaServiceImpl implements OllamaService {

  private final RestTemplate restTemplate;
  private final ObjectMapper objectMapper;
  private final DTOMapper dtoMapper;

  @Value(value = "${ollama.base-url}")
  private String ollamaBaseUrl;

  @Value(value = "${ollama.model.llama}")
  private String model;

  public OllamaServiceImpl(RestTemplate restTemplate, ObjectMapper objectMapper,
      DTOMapper dtoMapper) {
    this.restTemplate = restTemplate;
    this.objectMapper = objectMapper;
    this.dtoMapper = dtoMapper;
  }

  @Override
  public NewsAnalysisDTO analyzeNews(List<NewsItemDTO> newsList,
      Double recentChangePercent) {

    if (newsList == null || newsList.isEmpty()) {
      return this.dtoMapper.map(newsList, null, null,
          "No recent news available.");
    }

    try {
      StringBuilder newsText = new StringBuilder();
      for (int i = 0; i < Math.min(newsList.size(), 5); i++) {
        NewsItemDTO n = newsList.get(i);
        newsText.append(i + 1) //
            .append(". ") //
            .append(n.getHeadline()) //
            .append("\n") //
            .append(n.getSummary() != null ? n.getSummary() : "") //
            .append("\n\n");
      }

      String changeInfo = recentChangePercent != null
          ? String.format("Recent price change: %.2f%%", recentChangePercent)
          : "Recent price change: unknown";

      String prompt =
          """
              You are a financial analyst. Analyze the following %d news items and respond ONLY in valid JSON.

              For each news item, assign exactly one sentiment: "Positive", "Negative", or "Neutral".

              Response format:
              {
                "sentiments": ["<sentiment for news 1>", "<sentiment for news 2>", ...],
                "overallPrediction": "Rise" or "Drop" or "Neutral",
                "confidence": 0.0 to 1.0,
                "explanation": "short explanation combining news and recent price move"
              }

              Rules:
              - The sentiments array must contain exactly %d values (one per news item).
              - Each value must be exactly "Positive", "Negative", or "Neutral".
              - If news is insufficient or contradictory, set confidence lower (e.g. 0.3 or below).

              %s

              News:
              %s
              """
              .formatted(Math.min(newsList.size(), 5),
                  Math.min(newsList.size(), 5), changeInfo, newsText);

      Map<String, Object> request = Map.of("model", model, "prompt", prompt,
          "stream", false, "format", "json");

      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);
      HttpEntity<Map<String, Object>> enity =
          new HttpEntity<>(request, headers);

      @SuppressWarnings("unchecked")
      Map<String, Object> response =
          this.restTemplate.postForObject(ollamaBaseUrl, enity, Map.class);

      if (response != null && response.get("response") != null) {
        String json = response.get("response").toString();
        Map<String, Object> parsed =
            this.objectMapper.readValue(json, Map.class);

        @SuppressWarnings("unchecked")
        List<String> sentiments = (List<String>) parsed.get("sentiments");
        if (sentiments != null) {
          for (int i = 0; i < Math.min(sentiments.size(),
              newsList.size()); i++) {
            newsList.get(i).setSentiment(sentiments.get(i));
          }
        }

        return this.dtoMapper.map(newsList,
            (String) parsed.getOrDefault("overallPrediction", "Neutral"), //
            (Double) parsed.getOrDefault("confidence", null), //
            (String) parsed.getOrDefault("explanation",
                "Analysis unavailable."));
      }
    } catch (Exception e) {
      log.warn("Ollama analysis failed: {}", e.getMessage());
    }

    return this.dtoMapper.map(newsList, //
        null, //
        null, "AI analysis temporarily unavailable.");
  }


}
