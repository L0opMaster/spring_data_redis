package com.rediscache.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class EmployeesDtoResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String employeeNo;

    private String firstName;

    private String midInit;

    private String lastName;

    private String workDept;

    private String phoneNo;

    private Date hireDate;

    private String job;

    private String edLevel;

    private String sex;

    private Date birthDate;

    private BigDecimal salary;

    private Double bonus;

    private Double commission;
}