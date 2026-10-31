package com.project.stock.project_stock_data.scheduler;

import java.util.concurrent.atomic.AtomicBoolean;
import org.springframework.stereotype.Component;

@Component
public class SchedulerControl {
  private final AtomicBoolean quotePaused = new AtomicBoolean(false);

  public void pauseQuote() {
    quotePaused.set(true);
  }

  public void resumeQuote() {
    quotePaused.set(false);
  }

  public boolean isQuotePaused() {
    return quotePaused.get();
  }
}
