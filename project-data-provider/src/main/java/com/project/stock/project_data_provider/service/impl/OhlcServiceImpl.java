package com.project.stock.project_data_provider.service.impl;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.project.stock.project_data_provider.dto.OhlcDTO;
import com.project.stock.project_data_provider.service.OhlcService;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Service
public class OhlcServiceImpl implements OhlcService {
  private final RestTemplate restTemplate;
  private final ObjectMapper objectMapper;

  public OhlcServiceImpl(RestTemplate restTemplate, ObjectMapper objectMapper) {
    this.restTemplate = restTemplate;
    this.objectMapper = objectMapper;
  }

  @Override
  public List<OhlcDTO> getRecentOhlc(String symbol, LocalDate from) {
    List<OhlcDTO> result = new ArrayList<>();

    try {
      long period2 = Instant.now().getEpochSecond();

      LocalDate startDate = from != null ? from : LocalDate.of(2021, 1, 1);
      long period1 = startDate.atStartOfDay(ZoneOffset.UTC).toEpochSecond();

      String url = String.format(
          "https://query1.finance.yahoo.com/v8/finance/chart/%s?period1=%d&period2=%d&interval=1d&events=history",
          symbol, period1, period2);

      HttpHeaders headers = new HttpHeaders();
      headers.set("User-Agent", "Mozilla/5.0");
      HttpEntity<String> entity = new HttpEntity<>(headers);

      ResponseEntity<String> response =
          restTemplate.exchange(url, HttpMethod.GET, entity, String.class);

      String json = response.getBody();
      if (json == null)
        return result;

      JsonNode root = objectMapper.readTree(json);
      JsonNode chartResult = root.path("chart").path("result").get(0);
      if (chartResult == null || chartResult.isMissingNode())
        return result;

      JsonNode timestamps = chartResult.path("timestamp");
      JsonNode quote = chartResult.path("indicators").path("quote").get(0);

      for (int i = 0; i < timestamps.size(); i++) {
        long ts = timestamps.get(i).asLong();
        LocalDate tradeDate =
            Instant.ofEpochSecond(ts).atZone(ZoneOffset.UTC).toLocalDate();

        JsonNode openNode = quote.path("open").get(i);
        JsonNode highNode = quote.path("high").get(i);
        JsonNode lowNode = quote.path("low").get(i);
        JsonNode closeNode = quote.path("close").get(i);
        JsonNode volumeNode = quote.path("volume").get(i);

        if (openNode == null || openNode.isNull() || closeNode == null
            || closeNode.isNull()) {
          continue;
        }

        result.add(OhlcDTO.builder().tradeDate(tradeDate)
            .open(openNode.asDouble()).high(highNode.asDouble())
            .low(lowNode.asDouble()).close(closeNode.asDouble())
            .volume(volumeNode == null || volumeNode.isNull() ? 0L
                : volumeNode.asLong())
            .build());
      }
    } catch (Exception e) {
      log.error("Failed to fetch OHLC from Yahoo for {}: {}", symbol,
          e.getMessage());
    }
    return result;
  }
}
