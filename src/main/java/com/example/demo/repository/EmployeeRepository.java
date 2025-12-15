package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//we create interface, otherwise we will be force to implement all methods in Jparepository.
//JpaRepository<Object, PrimaryKey DataType>
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    Optional findByEmail(String email);

    Employee findByName(String name);
}
