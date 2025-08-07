package com.rohan.project;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TaskRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("command line runner and input given to runner");
        for(String arg : args) {
            System.out.println("Argument: " + arg);
        }
    }
}
