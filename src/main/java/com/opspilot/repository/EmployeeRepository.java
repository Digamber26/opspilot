
package com.opspilot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.opspilot.entity.Employee;

@Repository
public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

    // Search employee by name
    List<Employee> findByNameContainingIgnoreCase(String name);

    // Search employees by department
    List<Employee> findByDepartmentIgnoreCase(String department);

}
