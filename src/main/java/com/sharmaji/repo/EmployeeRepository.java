package com.sharmaji.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sharmaji.model.Employee;


public interface EmployeeRepository extends JpaRepository<Employee, Long>{
   
}
