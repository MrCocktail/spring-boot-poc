package com.example.oniapi.service;

import com.example.oniapi.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
    
@Service    
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    public List<com.example.oniapi.entity.Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public com.example.oniapi.entity.Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public com.example.oniapi.entity.Employee createEmployee(com.example.oniapi.entity.Employee employee) {
        return employeeRepository.save(employee);
    }

    public com.example.oniapi.entity.Employee updateUser(Long id, com.example.oniapi.entity.Employee userDetails) {
        com.example.oniapi.entity.Employee employee = employeeRepository.findById(id).orElse(null);
        if (employee != null) {
            employee.setNom(userDetails.getNom());
            employee.setPrenom(userDetails.getPrenom());
            employee.setEmail(userDetails.getEmail());
            employee.setTelephone(userDetails.getTelephone());
            employee.setSalaire(userDetails.getSalaire());
            employee.setPoste(userDetails.getPoste());
            employee.setDepartement(userDetails.getDepartement());
            return employeeRepository.save(employee);
        }
        return null;
    }

    public void deleteUser(Long id) {
        employeeRepository.deleteById(id);
    }

}
