package com.yogesh.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yogesh.ems.model.Employee;
import com.yogesh.ems.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	 @Autowired
	    private EmployeeRepository repository;

	    public Employee addEmployee(Employee emp){
	        return repository.save(emp);
	    }

	    public List<Employee> getAllEmployees(){
	        return repository.findAll();
	    }

	    public Employee getEmployeeById(int id){
	        return repository.findById(id).orElse(null);
	    }

	    public void deleteEmployee(int id){
	        repository.deleteById(id);
	    }

}
