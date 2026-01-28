package com.muiyurocodes.flyway_migration.repositories;

import com.muiyurocodes.flyway_migration.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByEmail(String email);
}
