package com.rediscache.controller;

import com.rediscache.dto.EmployeesDtoRequest;
import com.rediscache.dto.EmployeesDtoResponse;
import com.rediscache.service.EmployeesServices;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid; // Upgraded from javax
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employees")
public class EmployeesController {

    private final EmployeesServices employeesServices;

    @PostMapping
    public ResponseEntity<String> addEmployee(@Valid @RequestBody EmployeesDtoRequest request) {
        log.info("POST -- add employee {}", request.getEmployeeNo());
        String response = employeesServices.addEmp(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{empNo}")
    public ResponseEntity<EmployeesDtoResponse> findByEmpNo(@PathVariable String empNo) {
        log.info("GET -- request employee by employeeNo {}", empNo);
        EmployeesDtoResponse response = employeesServices.findByEmpNo(empNo);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/all")
    public ResponseEntity<List<EmployeesDtoResponse>> findAllEmployees() {
        log.info("GET -- request all employees");
        List<EmployeesDtoResponse> response = employeesServices.findAll();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{empNo}")
    public ResponseEntity<String> updateEmployee(
            @PathVariable String empNo,
            @Valid @RequestBody EmployeesDtoRequest request
    ) {
        log.info("PUT -- update employee by employeeNo {}", empNo);
        String response = employeesServices.updateEmp(request, empNo);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{empNo}")
    public ResponseEntity<String> deleteEmployee(@PathVariable String empNo) {
        log.info("DELETE -- delete employee by employeeNo {}", empNo);
        employeesServices.deleteEmp(empNo);
        return ResponseEntity.ok("Employee deleted successfully");
    }
}