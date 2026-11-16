package com.project.stock.project_stock_data.controller.impl;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.stock.project_stock_data.scheduler.SchedulerControl;
import com.project.stock.project_stock_data.service.OhlcUpdateService;
import com.project.stock.project_stock_data.service.ProfileUpdateService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/admin")
public class AdminController {
  private final ProfileUpdateService profileUpdateService;
  private final OhlcUpdateService ohlcUpdateService;
  private final SchedulerControl schedulerControl;

  public AdminController(ProfileUpdateService profileUpdateService,
      OhlcUpdateService ohlcUpdateService, SchedulerControl schedulerControl) {
    this.profileUpdateService = profileUpdateService;
    this.ohlcUpdateService = ohlcUpdateService;
    this.schedulerControl = schedulerControl;
  }

  @PostMapping("/profiles/refresh")
  public String refreshProfiles() {
    log.info("Pausing quote refresh for manual profile update");
    schedulerControl.pauseQuote();
    try {
      profileUpdateService.updateAllProfiles();
      return "Profile update completed";
    } finally {
      schedulerControl.resumeQuote();
      log.info("Resumed quote refresh");
    }
  }

  @PostMapping("/ohlc/refresh")
  public String refreshOhlc() {
    this.ohlcUpdateService.updateAllOhlc();
    return "OHLC update started";
  }
}
