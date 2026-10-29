package com.project.stock.project_stock_data.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.stock.project_stock_data.service.ProfileUpdateService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
  private final ProfileUpdateService profileUpdateService;

  public AdminController(ProfileUpdateService profileUpdateService) {
    this.profileUpdateService = profileUpdateService;
  }

  @PostMapping("/profiles/refresh")
  public String refreshProfiles() {
    profileUpdateService.updateAllProfiles();
    return "Profile update started";
  }
}
