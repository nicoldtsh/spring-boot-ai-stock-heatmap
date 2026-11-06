package com.project.stock.project_data_provider.model.mapper;

import org.springframework.stereotype.Component;
import com.project.stock.project_data_provider.dto.NewsDTO;
import com.project.stock.project_data_provider.dto.ProfileDTO;
import com.project.stock.project_data_provider.dto.QuoteDTO;
import com.project.stock.project_data_provider.model.dto.NewsResponse;
import com.project.stock.project_data_provider.model.dto.ProfileResponse;
import com.project.stock.project_data_provider.model.dto.QuoteResponse;

@Component
public class DTOMapper {

  public NewsDTO map(NewsResponse response) {
    return NewsDTO.builder() //
        .headline(response.getHeadline()) //
        .summary(response.getSummary()) //
        .source(response.getSource()) //
        .url(response.getUrl()) //
        .datetime(response.getDatetime()) //
        .image(response.getImage()) //
        .build();
  }

  public QuoteDTO map(QuoteResponse response, String symbol) {
    return QuoteDTO.builder() //
        .symbol(symbol) //
        .currentPrice(response.getCurrentPrice()) //
        .change(response.getChange()) //
        .changePercent(response.getChangePercent()) //
        .highPrice(response.getHighPrice()) //
        .lowPrice(response.getLowPrice()) //
        .openPrice(response.getOpenPrice()) //
        .previousClosePrice(response.getPreviousClosePrice()) //
        .timestamp(response.getTimestamp()) //
        .build();
  }

  public ProfileDTO map(ProfileResponse response, String symbol) {
    return ProfileDTO.builder() //
        .symbol(symbol) //
        .name(response.getName()) //
        .industry(response.getFinnhubIndustry()) //
        .marketCap(response.getMarketCapitalization()) //
        .logo(response.getLogo()) //
        .shareOutstanding(response.getShareOutstanding()) //
        .country(response.getCountry()) //
        .currency(response.getCurrency()) //
        .exchange(response.getExchange()) //
        .ipoDate(response.getIpoDate()) //
        .phone(response.getPhone()) //
        .website(response.getWeburl()) //
        .build();
  }
}
