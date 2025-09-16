package com.springbootwebtutorial.springbootwebtutorial.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.springbootwebtutorial.springbootwebtutorial.dto.EmployeeDTO;
import com.springbootwebtutorial.springbootwebtutorial.entities.EmployeeEntity;
import com.springbootwebtutorial.springbootwebtutorial.repositories.EmployeeRepository;
import com.springbootwebtutorial.springbootwebtutorial.services.EmployeeService;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/employees")
public class EmployeeController {

    // to create a get request method
    // @GetMapping("/getSecretMessage")
    // public String getMySecretMessage() {
    //     return "secret message: avbc@123#1xyz";
    // }

    // inject the EmployeeRepository in our controller
    // create a final data member and a constructor for its value
    // private final EmployeeRepository employeeRepository;
    private final EmployeeService employeeService;
    
    // public EmployeeController(EmployeeRepository employeeRepository) {
    //     this.employeeRepository = employeeRepository;
    // }

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // returns EmployeeDTO object
    // employeeID gets injected from the url to the parameter in the method using @PathVariable
    @GetMapping("/{employeeId}")
    // public EmployeeEntity getEmployeeById(@PathVariable Long employeeId) {
    //     // return new EmployeeDTO(employeeId, "Tanya", "tanya@gmail.com", 21, LocalDate.of(2025, 1, 26), true);
    //     // if the id returned is null then with the help of orElse, it will give null
    //     // return employeeRepository.findById(employeeId).orElse(null);
    //     return employeeService.getEmployeeById(employeeId).orElse(null);
    // }
    public EmployeeDTO getEmployeeById(@PathVariable(name="employeeId") Long id) {
        return employeeService.getEmployeeById(id);
    }

    @GetMapping("")
    // public List<EmployeeEntity> getAllEmployees(@RequestParam(required = false) Integer age, @RequestParam(required = false) String sortBy) {
    //     // return "Hi, age="+age+", sorted by="+sortBy;
    //     // return employeeRepository.findAll();
    //     return employeeService.findAll();
    // }

    public List<EmployeeDTO> getAllEmployees(@RequestParam(required = false, name="inputAge") Integer age, @RequestParam(required = false) String sortBy) {
        return employeeService.getAllEmployees();
    }

    // JSON data to java object 
    @PostMapping("")
    // public EmployeeEntity createNewEmployee(@RequestBody EmployeeEntity inputEmployee) { 
    //     // 100L because id is a Long datatype
    //     // inputEmployee.setId(100L);
    //     // return inputEmployee;
    //     return employeeRepository.save(inputEmployee);
    // }
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee){
        return employeeService.createNewEmployee(inputEmployee);
    }
    
    @PutMapping("/{employeeId}")
    public EmployeeDTO updateEmployeeById(@RequestBody EmployeeDTO employeeDTO, @PathVariable Long employeeId) {
        return employeeService.updateEmployeeById(employeeId, employeeDTO);
    }

    @DeleteMapping (path = "/{employeeId}")
    public void deleteEmployeeById(@PathVariable Long employeeId) {
        employeeService.deleteEmployeeById(employeeId);
    }
    
}
