package com.example.ems.service.impl;

import com.example.ems.service.EmployeeService;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.model.Employee;
import com.example.ems.dto.EmployeeRequest;
import com.example.ems.dto.EmployeeResponse;
import com.example.ems.exception.ResourceNotFoundException;
import com.example.ems.util.Mapper;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository repo;
    public EmployeeServiceImpl(EmployeeRepository repo) { this.repo = repo; }

    @Override
    public EmployeeResponse create(EmployeeRequest req) {
        if (repo.findByEmail(req.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists");
        }
        Employee e = Mapper.toEntity(req);
        Employee saved = repo.save(e);
        return Mapper.toResponse(saved);
    }

    @Override
    public EmployeeResponse update(Long id, EmployeeRequest req) {
        Employee e = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        e.setFirstName(req.getFirstName());
        e.setLastName(req.getLastName());
        e.setDepartment(req.getDepartment());
        e.setSalary(req.getSalary());
        e.setEmail(req.getEmail());
        return Mapper.toResponse(repo.save(e));
    }

    @Override
    public EmployeeResponse getById(Long id) {
        Employee e = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        return Mapper.toResponse(e);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Employee not found");
        repo.deleteById(id);
    }

    @Override
    public Page<EmployeeResponse> list(Pageable pageable) {
        return repo.findAll(pageable).map(Mapper::toResponse);
    }
}
