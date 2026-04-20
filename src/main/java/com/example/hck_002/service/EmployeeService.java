package com.example.hck_002.service;

import com.example.hck_002.model.Employee;
import com.example.hck_002.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repo;

    public List<Employee> findAll() {
        return repo.findAll();
    }

    public Employee findById(Long id) {
        return repo.search(id);
    }

    public void save(Employee employee) {
        repo.save(employee);
    }

    public void delete(Long id) {
        repo.delete(id);
    }

    public List<Employee> search(String keyword, String position){
        return repo.findAll().stream().filter(m->
                (keyword==null || keyword.isEmpty()
                        || m.getFullName().toLowerCase().contains(keyword.toLowerCase())
                        || m.getPosition().toLowerCase().contains(keyword.toLowerCase())
                ) &&
                        (position==null || position.isEmpty() || m.getPosition().equals(position))
        ).toList();
    }
}
