package com.rutuja.springboot_learning.controller;
import com.rutuja.springboot_learning.service.EmployeeService;
import java.util.List;
import com.rutuja.springboot_learning.entity.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//Makes the class  REST API controller

@RequestMapping("/api/employees")
public class EmployeeController {
	
	private final EmployeeService service;
	
	public EmployeeController(EmployeeService service) {
		this.service = service ;
		
	}
	
	//This GET APi is used to fetch all the employee records from the database
	//The request is receiver by the Controller and passed to the service layer 
	//the service layer calls the Repository findAll() method 
	//finally all employee records are returned as response
	@GetMapping("/employees")
	//Handles the GET request
	public List<Employee> getEmolpoyee() {
		return  service.getAllEmployee();
	}
	
	public  Employee getEmployeeById(@PathVariable int id ) {
		return  service.getEmployeeById( id);
	}
	
	
}
