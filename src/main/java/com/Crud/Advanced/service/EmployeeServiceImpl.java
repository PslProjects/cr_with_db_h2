package com.Crud.Advanced.service;

//import com.example.employeecrud.dto.*;
//import com.example.employeecrud.entity.Employee;
//import com.example.employeecrud.exception.ResourceNotFoundException;
//import com.example.employeecrud.repository.EmployeeRepository;
import com.Crud.Advanced.dto.EmployeeRequestDTO;
import com.Crud.Advanced.dto.EmployeeResponseDTO;
import com.Crud.Advanced.entities.Employee;
import com.Crud.Advanced.exception.ResourceNotFoundException;
import com.Crud.Advanced.repositories.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
//@RequiredArgsConstructor  // Lombok: constructor injection (best practice — no @Autowired field injection)
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    // ✅ @Transactional yahan isliye — agar beech mein exception aa jaaye
    //    toh poora operation rollback ho jaayega (DB mein partial data nahi jayega)
    @Override
    @Transactional
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto) {
        if (employeeRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists: " + dto.getEmail());
        }

        Employee employee = Employee.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .department(dto.getDepartment())
                .salary(dto.getSalary())
                .build();

        Employee saved = employeeRepository.save(employee);
        return mapToResponseDTO(saved);
    }

    @Override
    public EmployeeResponseDTO getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        return mapToResponseDTO(employee);
    }

    @Override
    public List<EmployeeResponseDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // ✅ Update mein bhi @Transactional — read + write ek transaction mein
    @Override
    @Transactional
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO dto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());

        // @Transactional hone se explicitly save() nahi karna padta —
        // dirty checking automatic save kar deta hai transaction end par
        return mapToResponseDTO(employee);
    }

    @Override
    @Transactional
    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }

    @Override
    public Double getSecondLargestSalary() {
        return employeeRepository.findSecondLargestSalary();
    }

    @Override
    public List<EmployeeResponseDTO> getByDepartment(String department) {
        return employeeRepository.findByDepartmentOrderedBySalary(department)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // ✅ Helper: Entity → DTO conversion
    private EmployeeResponseDTO mapToResponseDTO(Employee e) {
        return EmployeeResponseDTO.builder()
                .id(e.getId())
                .name(e.getName())
                .email(e.getEmail())
                .department(e.getDepartment())
                .salary(e.getSalary())
                .createdAt(e.getCreatedAt())
                .build();
    }
}