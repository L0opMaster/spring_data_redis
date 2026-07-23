package com.rediscache.service;

import com.rediscache.dto.EmployeesDtoRequest;
import com.rediscache.dto.EmployeesDtoResponse;

import java.util.List;

public interface EmployeesServices {

    String addEmp(EmployeesDtoRequest empRequest);

    EmployeesDtoResponse findByEmpNo(String empNo);

    List<EmployeesDtoResponse> findAll();

    String updateEmp(EmployeesDtoRequest empRequest, String empNo);

    void deleteEmp(String empNo);
}