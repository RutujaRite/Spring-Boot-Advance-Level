package com.rutuja.springboot_learning.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.rutuja.springboot_learning.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {

}
