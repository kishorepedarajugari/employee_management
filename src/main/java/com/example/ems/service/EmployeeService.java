package com.example.ems.service;

import com.example.ems.dto.EmployeeRequest;
import com.example.ems.dto.EmployeeResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {
    EmployeeResponse create(EmployeeRequest req);
    EmployeeResponse update(Long id, EmployeeRequest req);
    EmployeeResponse getById(Long id);
    void delete(Long id);
    Page<EmployeeResponse> list(Pageable pageable);
}
