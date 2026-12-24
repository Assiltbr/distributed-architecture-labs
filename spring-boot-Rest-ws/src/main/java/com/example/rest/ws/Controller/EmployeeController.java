package com.example.rest.ws.Controller;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import com.example.rest.ws.Exception.ResourceNotFoundException;
import com.example.rest.ws.Model.Employee;
import com.example.rest.ws.Repository.EmployeeRepository;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/v1")
public class EmployeeController {
    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository) { this.repository = repository; }

    @GetMapping("/employees")
    public List<Employee> getAll() { return repository.findAll(); }

    @GetMapping("/employees/{id}")
    public Employee getById(@PathVariable("id") Long id) {
        return repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Employee not found for this id :: " + id));
    }

    @PostMapping("/employees")
    public Employee create(@RequestBody Employee employee) { return repository.save(employee); }

    @PutMapping("/employees/{id}")
    public Employee update(@PathVariable("id") Long id, @RequestBody Employee details) {
        Employee employee = getById(id);
        employee.setFirstName(details.getFirstName());
        employee.setLastName(details.getLastName());
        employee.setEmailId(details.getEmailId());
        return repository.save(employee);
    }

    @DeleteMapping("/employees/{id}")
    public Map<String, Boolean> delete(@PathVariable("id") Long id) {
        repository.delete(getById(id));
        return Map.of("deleted", true);
    }
}