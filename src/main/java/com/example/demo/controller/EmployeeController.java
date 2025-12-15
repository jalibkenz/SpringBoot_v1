package com.example.demo.controller;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //creating API
    @PostMapping("/createEmployees")
    public String createEmployee(@RequestBody Employee employee){
        employeeService.createEmployee(employee);
        return "Saved Successfully";
    }

    //findEmployees API
    @GetMapping("/findEmployees")
    public List<Employee> findEmployees(){
        return employeeService.findEmployees();
    }

    //findEmployeeById API
    @GetMapping("/findEmployeeById/{id}")
    public Employee findEmployeeById(@PathVariable Integer id){
        return employeeService.findEmployeesById(id);
    }

    //findEmployeesByName API
    @GetMapping("/findEmployeeByName/{name}")
    public Employee findEmployeeByName(@PathVariable String name){
        return employeeService.findEmployeeByName(name);
    }

    @PostMapping("/updateEmployeeByName")
    public Employee updateEmployeeByName(@PathVariable String name){
        return employeeService.updateEmployeeBy
    }
}
