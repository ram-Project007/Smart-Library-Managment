package com.smartlibrary.library.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DueReminderScheduler {

    @Scheduled(cron = "0 0 9 * * ?")
    public void reminder() {

        System.out.println("Checking due books...");

    }

}
