package com.project.stock.project_stock_data.model.mapper;

import java.time.LocalDate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import com.project.stock.project_stock_data.dto.ProfileCacheDTO;
import com.project.stock.project_stock_data.entity.StockEntity;
import com.project.stock.project_stock_data.entity.StockProfileEntity;

@Mapper(componentModel = "spring")
public interface StockProfileEntityMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "stockEntity", source = "stock")
  @Mapping(target = "ipoDate", source = "dto.ipoDate",
      qualifiedByName = "parseDate")
  @Mapping(target = "name", source = "dto.name")
  @Mapping(target = ".", source = "dto")
  StockProfileEntity map(ProfileCacheDTO dto, StockEntity stock);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "stockEntity", ignore = true)
  void updateEntity(@MappingTarget StockProfileEntity entity,
      ProfileCacheDTO dto);

  @Named("parseDate")
  default LocalDate parseDate(String date) {
    if (date == null || date.isBlank())
      return null;
    try {
      return LocalDate.parse(date);
    } catch (Exception e) {
      return null;
    }
  }
}
