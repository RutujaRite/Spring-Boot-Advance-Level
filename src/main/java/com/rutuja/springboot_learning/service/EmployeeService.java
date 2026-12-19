package com.rutuja.springboot_learning.service;
import com.rutuja.springboot_learning.repository.EmployeeRepository;
import com.rutuja.springboot_learning.entity.Employee;

import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class EmployeeService {
      private final EmployeeRepository  repository;

    public EmployeeService(EmployeeRepository  repository) {
	this.repository= repository;
	
}
public List<Employee>getAllEmployee(){
	return repository.findAll();
}

public Employee getEmployeeById(int id) {
	return repository.findById(id).orElseThrow(()->new RuntimeException("EmployeeNot found"));
}
}
