package com.tjetc.common;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Slf4j
public class DemoScheduled {
    //@Scheduled(cron = "30/2 * * * * *")
    public void testScheduled(){
        log.info("testScheduled,{}", LocalDateTime.now().toString());
    }
}
