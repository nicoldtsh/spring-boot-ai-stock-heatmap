package com.project.stock.project_stock_data.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.project.stock.project_stock_data.service.ProfileUpdateService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class ProfileUpdateScheduler {
  private final ProfileUpdateService profileUpdateService;

  public ProfileUpdateScheduler(ProfileUpdateService profileUpdateService) {
    this.profileUpdateService = profileUpdateService;
  }

  @Scheduled(cron = "0 0 6 * * ?")
  public void updateProfilesDaily() {
    log.info("Triggered daily profile update");
    profileUpdateService.updateAllProfiles();
  }
}
