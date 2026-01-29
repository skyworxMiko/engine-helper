package com.ilkeiapps.slik.indexhelper.config;

import com.ilkeiapps.slik.indexhelper.service.EximService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.concurrent.locks.ReentrantLock;

@Slf4j
@Configuration
@EnableScheduling
@RequiredArgsConstructor
public class BatchConfig {

    private final EximService eximService;
    private final ReentrantLock lock = new ReentrantLock();

    @Scheduled(fixedRateString = "${spring.schedule.fixrate}")
    public void run() throws Exception {
        log.info("run >>> staring scheduled job");
        if (lock.tryLock()) {
            try {
                eximService.run();
                eximService.runCheck();
            } catch (Exception e) {
                /* ignore */
            } finally {
                lock.unlock();
            }
        }
    }
}
