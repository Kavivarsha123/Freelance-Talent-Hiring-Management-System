package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository repo;

    @Override
    public Department addDepartment(Department department) {
        return repo.save(department);
    }

    @Override
    public List<Department> getAllDepartments() {
        return repo.findAll();
    }

    @Override
    public Department getDepartmentById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Department updateDepartment(int id, Department department) {
        Department existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setDepartmentName(department.getDepartmentName());
        existing.setContactEmail(department.getContactEmail());
        existing.setContactPhone(department.getContactPhone());

        return repo.save(existing);
    }

    @Override
    public Page<Department> getAllDepartments(Pageable pageable) {
        return repo.findAll(pageable);
    }
}
