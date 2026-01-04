package com.example.demo.service;

import java.time.LocalDateTime;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.EmployeeRepository;
import com.example.demo.Repository.SalaryProcessRepository;
import com.example.demo.model.Employee;
import com.example.demo.model.SalaryProcess;

@Service
public class PayrollService {

    private final EmployeeRepository empRepo;
    private final SalaryProcessRepository processRepo;

    public PayrollService(EmployeeRepository empRepo,
                          SalaryProcessRepository processRepo) {
        this.empRepo = empRepo;
        this.processRepo = processRepo;
    }

    // ===== SALARY INSERT (SYNC) =====
    public void insertSalary() {
        empRepo.save(new Employee(null, "Ravi", 50000, true));
        empRepo.save(new Employee(null, "Amit", 60000, true));

        System.out.println("✅ Salary inserted into employee table");
    }

    // ===== PROCESS TABLE INSERT (ASYNC) =====
    @Async
    public void insertSalaryProcess() {
        SalaryProcess sp =
            new SalaryProcess(null, LocalDateTime.now(), "SUCCESS");

        processRepo.save(sp);

        System.out.println("✅ Salary process table updated");
    }
}
