package com.rediscache.service.imp;

import com.rediscache.dto.EmployeesDtoRequest;
import com.rediscache.dto.EmployeesDtoResponse;
import com.rediscache.exception.EmployeesException;
import com.rediscache.model.Employees;
import com.rediscache.repository.EmployeesRepository;
import com.rediscache.service.EmployeesServices;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeesServiceImp implements EmployeesServices {

    private final EmployeesRepository employeesRepository;
    private final ModelMapper modelMapper;

    private static final String EMPLOYEE_CACHE = "employees";

    @Override
    @CacheEvict(value = EMPLOYEE_CACHE, key = "'all'") // Evict list cache when a new employee is added
    public String addEmp(EmployeesDtoRequest empRequest) {
        employeesRepository.findByEmployeeNo(empRequest.getEmployeeNo())
                .ifPresent(employee -> {
                    throw new EmployeesException(
                            "Employee with employeeNo " + employee.getEmployeeNo() + " already exists",
                            HttpStatus.CONFLICT
                    );
                });

        Employees employee = modelMapper.map(empRequest, Employees.class);
        employeesRepository.save(employee);
        log.info("DATABASE -- employee saved {}", employee.getEmployeeNo());
        return "Employee added successfully";
    }

    @Override
    @Cacheable(value = EMPLOYEE_CACHE, key = "#empNo")
    public EmployeesDtoResponse findByEmpNo(String empNo) {
        log.info("DATABASE -- fetching employee {}", empNo);
        Employees employee = employeesRepository.findByEmployeeNo(empNo)
                .orElseThrow(() -> new EmployeesException(
                        "Employee not found with employeeNo " + empNo,
                        HttpStatus.NOT_FOUND
                ));
        return modelMapper.map(employee, EmployeesDtoResponse.class);
    }

    // FIXED: Removed invalid #empNo key parameter mapping. Now uses a static identifier.
    @Override
    @Cacheable(value = EMPLOYEE_CACHE, key = "'all'")
    public List<EmployeesDtoResponse> findAll() {
        log.info("DATABASE -- fetching all employees");
        return employeesRepository.findAll()
                .stream()
                .map(employee -> modelMapper.map(employee, EmployeesDtoResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    @CacheEvict(value = EMPLOYEE_CACHE, allEntries = true) // Clears both the single entity cache and list cache
    public String updateEmp(EmployeesDtoRequest empRequest, String empNo) {
        log.info("DATABASE -- updating employee {}", empNo);
        Employees employee = employeesRepository.findByEmployeeNo(empNo)
                .orElseThrow(() -> new EmployeesException(
                        "Employee not found with employeeNo " + empNo,
                        HttpStatus.NOT_FOUND
                ));

        modelMapper.map(empRequest, employee);
        employee.setEmployeeNo(empNo);
        employeesRepository.save(employee);
        log.info("CACHE -- removed employee cache entries");
        return "Employee updated successfully";
    }

    @Override
    @CacheEvict(value = EMPLOYEE_CACHE, allEntries = true)
    public void deleteEmp(String empNo) {
        log.info("DATABASE -- deleting employee {}", empNo);
        Employees employee = employeesRepository.findByEmployeeNo(empNo)
                .orElseThrow(() -> new EmployeesException(
                        "Employee not found with employeeNo " + empNo,
                        HttpStatus.NOT_FOUND
                ));

        employeesRepository.delete(employee);
        log.info("CACHE -- removed employee cache entries");
    }
}