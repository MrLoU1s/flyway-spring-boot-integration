package com.muiyurocodes.flyway_migration.services;

import com.muiyurocodes.flyway_migration.dtos.EmployeeDTO;


public interface EmployeeService {

    EmployeeDTO getEmployeeById(Long id);
    EmployeeDTO createNewEmployee(EmployeeDTO employeeDTO);
    EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO);
    void deleteEmployee(Long id);

}
