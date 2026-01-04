package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.SalaryProcess;

public interface SalaryProcessRepository extends JpaRepository<SalaryProcess, Long> {

}
