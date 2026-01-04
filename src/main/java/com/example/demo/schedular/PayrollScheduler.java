package com.example.demo.schedular;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.service.PayrollService;
@Component
public class PayrollScheduler {

	
	
	

    private final PayrollService service;

    public PayrollScheduler(PayrollService service) {
        this.service = service;
    }

 // // ⏳ AFTER 2 MINUTES FROM APP START
    @Scheduled(initialDelay = 2 * 60 * 1000, fixedDelay = Long.MAX_VALUE)
    public void runSalary() {
        System.out.println("⏰ Salary started (after 2 minutes)");
        service.insertSalary();
    }

    // ⏳ AFTER 4 MINUTES FROM APP START
    @Scheduled(initialDelay = 4 * 60 * 1000, fixedDelay = Long.MAX_VALUE)
    public void runSalaryProcess() {
        System.out.println("⏰ Salary process started (after 4 minutes)");
        service.insertSalaryProcess();
    }
    
    
    
    
    
}
