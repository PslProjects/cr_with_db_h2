package com.Crud.Advanced.h2;

import com.Crud.Advanced.entities.Employee;
import com.Crud.Advanced.repositories.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataLoader {

    private final EmployeeRepository repository;

    @Bean
    CommandLineRunner loadData() {
        return args -> {

            repository.save(Employee.builder()
                    .name("Rahul Sharma")
                    .email("rahul@gmail.com")
                    .department("IT")
                    .salary(50000.0)
                    .build());

            repository.save(Employee.builder()
                    .name("Priya Verma")
                    .email("priya@gmail.com")
                    .department("HR")
                    .salary(60000.0)
                    .build());

            repository.save(Employee.builder()
                    .name("Amit Singh")
                    .email("amit@gmail.com")
                    .department("Finance")
                    .salary(55000.0)
                    .build());

            repository.save(Employee.builder()
                    .name("Neha Gupta")
                    .email("neha@gmail.com")
                    .department("IT")
                    .salary(70000.0)
                    .build());
        };
    }
}