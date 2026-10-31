package com.project.stock.project_stock_data.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.project.stock.project_stock_data.service.ProfileUpdateService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class ProfileUpdateScheduler {
  private final ProfileUpdateService profileUpdateService;
  private final SchedulerControl schedulerControl;

  public ProfileUpdateScheduler(ProfileUpdateService profileUpdateService,
      SchedulerControl schedulerControl) {
    this.profileUpdateService = profileUpdateService;
    this.schedulerControl = schedulerControl;
  }

  @Scheduled(cron = "0 0 6 * * ?")
  public void updateProfilesDaily() {
    log.info("Pausing quote refresh for profile update");
    schedulerControl.pauseQuote();

    try {
      profileUpdateService.updateAllProfiles();
    } finally {
      schedulerControl.resumeQuote();
      log.info("Resumed quote refresh");
    }
  }
}
