package com.example.hck_002.repository;

import com.example.hck_002.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepository {
    private List<Employee> list=new ArrayList<>();

    public List<Employee> findAll() {
        return list;
    }

    public Employee search(Long id) {
        return list.stream().filter(e-> e.getId().equals(id))
                .findFirst().orElse(null);
    }

    public void save(Employee employee) {
        if(employee.getId()==null){
            employee.setId(System.currentTimeMillis());
            list.add(employee);
        }else {
            update(employee);
        }
    }

    public void update(Employee employee) {
        for(int i=0;i<list.size();i++){
            if(list.get(i).getId().equals(employee.getId())){
                list.set(i, employee);
            }
        }
    }

    public void delete(Long id) {
        list.removeIf(e->e.getId().equals(id));
    }
}
