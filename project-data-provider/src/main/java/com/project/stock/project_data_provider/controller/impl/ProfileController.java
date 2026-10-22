package com.project.stock.project_data_provider.controller.impl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.stock.project_data_provider.controller.ProfileControllerOperation;
import com.project.stock.project_data_provider.dto.ProfileDTO;
import com.project.stock.project_data_provider.service.ProfileService;

@RestController
@RequestMapping("/api/v1")
public class ProfileController implements ProfileControllerOperation {
  private final ProfileService profileService;

  public ProfileController(ProfileService profileService) {
    this.profileService = profileService;
  }

  @Override
  public ProfileDTO getProfile(String symbol) {
    return this.profileService.getProfile(symbol);
  }
}
