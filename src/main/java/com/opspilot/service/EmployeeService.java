
package com.opspilot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.opspilot.entity.Employee;
import com.opspilot.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // CREATE EMPLOYEE
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // GET ALL EMPLOYEES
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // GET EMPLOYEE BY ID
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Employee not found"));
    }

    // UPDATE EMPLOYEE
    public Employee updateEmployee(Long id, Employee updatedEmployee) {

        Employee employee = getEmployeeById(id);

        employee.setName(updatedEmployee.getName());
        employee.setEmail(updatedEmployee.getEmail());
        employee.setDepartment(updatedEmployee.getDepartment());

        return employeeRepository.save(employee);
    }

    // DELETE EMPLOYEE
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
    public List<Employee> searchByName(String name) {
    return employeeRepository.findByNameContainingIgnoreCase(name);
}

public List<Employee> searchByDepartment(String department) {
    return employeeRepository.findByDepartmentIgnoreCase(department);
}
// PAGINATION
public Page<Employee> getEmployeesWithPagination(
        int page, int size) {

    Pageable pageable = PageRequest.of(page, size);

    return employeeRepository.findAll(pageable);
}
// SORTING
public List<Employee> getEmployeesWithSorting(
        String sortBy, String direction) {

    Sort sort;

    if (direction.equalsIgnoreCase("desc")) {
        sort = Sort.by(sortBy).descending();
    } else {
        sort = Sort.by(sortBy).ascending();
    }

    return employeeRepository.findAll(sort);
}
}
