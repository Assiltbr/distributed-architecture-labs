package com.example.rest.ws.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.rest.ws.Model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}