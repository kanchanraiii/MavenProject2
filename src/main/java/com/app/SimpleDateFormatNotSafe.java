package com.app;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class SimpleDateFormatNotSafe {

   
    private static final SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) {

        ExecutorService pool = Executors.newFixedThreadPool(10);

        System.out.println("Submitting tasks to 10 threads...");

        for (int i = 0; i < 20; i++) {
            pool.submit(() -> {
                String threadName = Thread.currentThread().getName();
                try {
                    
                    Date date = formatter.parse("2025-11-01 10:30:00");
                    
                    System.out.println(threadName + " successfully parsed: " + date);
                
                } catch (Exception e) {
                    
                    System.err.println(threadName + " FAILED to parse! Error: " + e.getMessage());
                }
            });
        }

        pool.shutdown();
    }
}

