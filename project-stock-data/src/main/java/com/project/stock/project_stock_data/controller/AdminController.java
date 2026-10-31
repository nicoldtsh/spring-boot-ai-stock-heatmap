package com.project.stock.project_stock_data.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.stock.project_stock_data.service.OhlcUpdateService;
import com.project.stock.project_stock_data.service.ProfileUpdateService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
  private final ProfileUpdateService profileUpdateService;
  private final OhlcUpdateService ohlcUpdateService;

  public AdminController(ProfileUpdateService profileUpdateService,
      OhlcUpdateService ohlcUpdateService) {
    this.profileUpdateService = profileUpdateService;
    this.ohlcUpdateService = ohlcUpdateService;
  }

  @PostMapping("/profiles/refresh")
  public String refreshProfiles() {
    profileUpdateService.updateAllProfiles();
    return "Profile update started";
  }

  @PostMapping("/ohlc/refresh")
  public String refreshOhlc() {
    this.ohlcUpdateService.updateAllOhlc();
    return "OHLC update started";
  }
}
