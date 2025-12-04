package com.example.ems.util;

import com.example.ems.model.Employee;
import com.example.ems.dto.EmployeeRequest;
import com.example.ems.dto.EmployeeResponse;

public class Mapper {
    public static Employee toEntity(EmployeeRequest req) {
        Employee e = new Employee();
        e.setFirstName(req.getFirstName());
        e.setLastName(req.getLastName());
        e.setEmail(req.getEmail());
        e.setDepartment(req.getDepartment());
        e.setSalary(req.getSalary());
        return e;
    }
    public static EmployeeResponse toResponse(Employee e) {
        EmployeeResponse r = new EmployeeResponse();
        r.setId(e.getId());
        r.setFirstName(e.getFirstName());
        r.setLastName(e.getLastName());
        r.setEmail(e.getEmail());
        r.setDepartment(e.getDepartment());
        r.setSalary(e.getSalary());
        r.setCreatedAt(e.getCreatedAt() != null ? e.getCreatedAt().toString() : null);
        return r;
    }
}
