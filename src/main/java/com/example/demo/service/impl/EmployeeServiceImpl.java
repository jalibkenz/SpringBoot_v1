package com.example.demo.service.impl;

import com.example.demo.entity.Employee;
import com.example.demo.exception.UserNameAlreadyExistException;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final  EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void createEmployee(Employee employee) {
        //check if employee already exist or not
        Optional email = employeeRepository.findByEmail(employee.getEmail());
        if (email.isEmpty()) {
            employeeRepository.save(employee);
        }else throw new UserNameAlreadyExistException("User already exist");
    }

    @Override
    public List<Employee> findEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee findEmployeesById(Integer id) {
        return employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employees not found"));
    }

    @Override
    public Employee findEmployeeByName(String name) {
        return employeeRepository.findByName(name);
    }
}
