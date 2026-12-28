
package com.opspilot.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.opspilot.entity.Employee;
import com.opspilot.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE EMPLOYEE
    @PostMapping
    public ResponseEntity<Employee> createEmployee(
            @Valid @RequestBody Employee employee) {

        return ResponseEntity.ok(
                employeeService.saveEmployee(employee));
    }

    // GET ALL EMPLOYEES
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {

        return ResponseEntity.ok(
                employeeService.getAllEmployees());
    }

    // GET EMPLOYEE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeService.getEmployeeById(id));
    }
    // SEARCH EMPLOYEE BY NAME
@GetMapping("/search")
public ResponseEntity<List<Employee>> searchByName(
        @RequestParam String name) {

    return ResponseEntity.ok(
            employeeService.searchByName(name));
}

// SEARCH EMPLOYEE BY DEPARTMENT
@GetMapping("/department")
public ResponseEntity<List<Employee>> searchByDepartment(
        @RequestParam String department) {

    return ResponseEntity.ok(
            employeeService.searchByDepartment(department));
}

    // UPDATE EMPLOYEE
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Employee employee) {

        return ResponseEntity.ok(
                employeeService.updateEmployee(id, employee));
    }

    // DELETE EMPLOYEE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.ok(
                "Employee deleted successfully");
    }
    // PAGINATION
@GetMapping("/page")
public ResponseEntity<Page<Employee>> getEmployeesWithPagination(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size) {

    return ResponseEntity.ok(
            employeeService.getEmployeesWithPagination(page, size));
}

// SORTING
@GetMapping("/sort")
public ResponseEntity<List<Employee>> getEmployeesWithSorting(
        @RequestParam(defaultValue = "name") String sortBy,
        @RequestParam(defaultValue = "asc") String direction) {

    return ResponseEntity.ok(
            employeeService.getEmployeesWithSorting(sortBy, direction));
}
}
