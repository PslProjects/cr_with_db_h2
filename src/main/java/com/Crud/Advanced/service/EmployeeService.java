package com.Crud.Advanced.service;

//import com.example.employeecrud.dto.*;
import com.Crud.Advanced.dto.EmployeeRequestDTO;
import com.Crud.Advanced.dto.EmployeeResponseDTO;

import java.util.List;

public interface EmployeeService {
    EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto);
    EmployeeResponseDTO getEmployeeById(Long id);
    List<EmployeeResponseDTO> getAllEmployees();
    EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO dto);
    void deleteEmployee(Long id);
    Double getSecondLargestSalary();
    List<EmployeeResponseDTO> getByDepartment(String department);
}