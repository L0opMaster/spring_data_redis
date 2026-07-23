package com.rediscache.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank; // Upgraded from javax
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class EmployeesDtoRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotBlank(message = "Employee number is required")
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