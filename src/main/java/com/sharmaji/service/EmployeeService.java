package com.sharmaji.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sharmaji.dto.EmployeeRequest;
import com.sharmaji.dto.EmployeeResponse;
import com.sharmaji.model.Employee;
import com.sharmaji.repo.EmployeeRepository;

@Service
public class EmployeeService {
    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }



    private EmployeeResponse toResponse(Employee employee) {

        return new EmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getDepartment(),
                employee.getSalary(),
                employee.getCreatedAt()
        );
    }



    public EmployeeResponse addNewEmployee(EmployeeRequest empoyeeRequest) {
        Employee employee =  new Employee();
        employee.setName(empoyeeRequest.name());
        employee.setDepartment(empoyeeRequest.department());
        employee.setSalary(empoyeeRequest.salary());
        Employee savedEmployee = employeeRepository.save(employee);
        return toResponse(savedEmployee);
    }



    public EmployeeResponse getEmployeeById(Long id) {

      Employee emp = employeeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

      return toResponse(emp);
    }



    public List<EmployeeResponse> getAllEmployee() {
       List<Employee> employees = employeeRepository.findAll();
       List<EmployeeResponse> employeeResponses = employees.stream()
       .map(emp ->  toResponse(emp))
       .toList();
       return employeeResponses;
    }



    public EmployeeResponse updateEmployee(EmployeeRequest employeeRequest, Long id) {

       Employee employee = employeeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setName(employeeRequest.name());
        employee.setDepartment(employeeRequest.department());
        employee.setSalary(employeeRequest.salary());

        Employee savedEmployee = employeeRepository.save(employee);

        return toResponse(savedEmployee);
    }



    public void deleteEmployee(Long id) {
       if(!employeeRepository.existsById(id)){
        throw new RuntimeException("Empolyee not exist");
       }
       employeeRepository.deleteById(id);
    }

}
