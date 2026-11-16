package com.project.stock.project_stock_data.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.project.stock.project_stock_data.service.OhlcUpdateService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class OhlcUpdateScheduler {
  private final OhlcUpdateService ohlcUpdateService;

  public OhlcUpdateScheduler(OhlcUpdateService ohlcUpdateService) {
    this.ohlcUpdateService = ohlcUpdateService;
  }


  @Scheduled(cron = "0 0 6 * * MON-FRI")
  public void updaupdateOhlcDaily() {
    log.info("Triggered daily OHLC update");
    ohlcUpdateService.updateAllOhlc();
  }
}
