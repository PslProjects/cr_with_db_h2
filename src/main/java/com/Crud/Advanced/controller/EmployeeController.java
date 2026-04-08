package com.Crud.Advanced.controller;

//import com.example.employeecrud.dto.*;
//import com.example.employeecrud.service.EmployeeService;
import com.Crud.Advanced.dto.EmployeeRequestDTO;
import com.Crud.Advanced.dto.EmployeeResponseDTO;
import com.Crud.Advanced.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // POST /api/employees — New employee create karo
    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmployee(
            @Valid @RequestBody EmployeeRequestDTO dto) {
        EmployeeResponseDTO response = employeeService.createEmployee(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);  // 201
    }

    // GET /api/employees/{id} — Ek employee fetch karo
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployee(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));  // 200
    }

    // GET /api/employees — Sab employees
    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // PUT /api/employees/{id} — Update karo
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO dto) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, dto));
    }

    // DELETE /api/employees/{id} — Delete karo
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted successfully");  // 200
    }

    // GET /api/employees/second-largest-salary — Custom native query
    @GetMapping("/second-largest-salary")
    public ResponseEntity<Double> getSecondLargestSalary() {
        return ResponseEntity.ok(employeeService.getSecondLargestSalary());
    }

    // GET /api/employees/department/{dept} — Custom JPQL query
    @GetMapping("/department/{dept}")
    public ResponseEntity<List<EmployeeResponseDTO>> getByDepartment(
            @PathVariable String dept) {
        return ResponseEntity.ok(employeeService.getByDepartment(dept));
    }
}