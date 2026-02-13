package com.hartford.example.MTM.repository;

import com.hartford.example.MTM.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
