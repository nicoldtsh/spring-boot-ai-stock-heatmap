package com.project.stock.project_stock_data.scheduler;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.project.stock.project_stock_data.entity.StockEntity;
import com.project.stock.project_stock_data.repository.StockRepository;
import com.project.stock.project_stock_data.service.QuoteCacheService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class QuoteRefreshScheduler {

    private final StockRepository stockRepository;
    private final QuoteCacheService quoteCacheService;
    private final SchedulerControl schedulerControl;

    private final AtomicInteger currentIndex = new AtomicInteger();
    private List<StockEntity> stocks;

    public QuoteRefreshScheduler(StockRepository stockRepository,
            QuoteCacheService quoteCacheService,
            SchedulerControl schedulerControl) {
        this.stockRepository = stockRepository;
        this.quoteCacheService = quoteCacheService;
        this.schedulerControl = schedulerControl;
    }

    @Scheduled(fixedDelay = 1000)
    public void refreshNextQuote() {
        if (schedulerControl.isQuotePaused()) {
            log.debug("Quote refresh is paused, skip");
            return;
        }

        if (stocks == null || stocks.isEmpty()) {
            stocks = this.stockRepository.findAll();

            if (stocks.isEmpty()) {
                log.warn("No stocks found in database, skip quote refresh");
                return;
            }

            log.info("Loaded {} stocks for quote refresh scheduler",
                    stocks.size());
        }


        int index = currentIndex.getAndUpdate(i -> (i + 1) % stocks.size());

        StockEntity stock = stocks.get(index);

        log.info("Refreshing quote for {} ({}/{})", stock.getSymbol(),
                index + 1, stocks.size());
        this.quoteCacheService.refreshQuote(stock.getSymbol());
    }
}

