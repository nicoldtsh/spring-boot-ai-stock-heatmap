package com.project.stock.project_data_provider.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.project.stock.project_data_provider.dto.ProfileDTO;

public interface ProfileControllerOperation {
  @GetMapping (value = "/profile/{symbol}")
  ProfileDTO getProfile(@PathVariable String symbol);
}
