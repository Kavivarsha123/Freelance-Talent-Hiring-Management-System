package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

    @Override
    public User addUser(User user) {

        if (user.getDepartment() != null &&
            user.getDepartment().getDepartmentId() > 0) {

            Department dept = new Department();
            dept.setDepartmentId(user.getDepartment().getDepartmentId());
            user.setDepartment(dept);
        }

        return repo.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    @Override
    public User getUserById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public User updateUser(int id, User user) {
        User existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setUsername(user.getUsername());
        existing.setEmail(user.getEmail());
        existing.setRole(user.getRole());
        existing.setPhoneNumber(user.getPhoneNumber());

        return repo.save(existing);
    }

    @Override
    public void deleteUser(int id) {
        repo.deleteById(id);
    }
}
