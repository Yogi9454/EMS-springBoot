package com.yogesh.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yogesh.ems.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Integer>{

}
