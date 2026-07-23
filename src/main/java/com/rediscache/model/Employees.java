package com.rediscache.model;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@Entity
@Table(name = "employees")
public class Employees implements Serializable {

    private static final long serialVersionUID = 471567812343301018L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_no", unique = true, nullable = false)
    private String employeeNo;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "mid_init")
    private String midInit;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "work_department")
    private String workDept;

    @Column(name = "phone_number")
    private String phoneNo;

    @Column(name = "hire_date")
    private Date hireDate;

    private String job;

    @Column(name = "ed_level")
    private String edLevel;

    private String sex;

    @Column(name = "birth_date")
    private Date birthDate;

    private BigDecimal salary;

    private Double bonus;

    private Double commission;
}