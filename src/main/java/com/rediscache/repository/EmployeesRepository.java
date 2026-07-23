package com.rediscache.repository;

import com.rediscache.model.Employees;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeesRepository extends JpaRepository<Employees,Long> {
    Optional<Employees> findByEmployeeNo(String empNo);
}
