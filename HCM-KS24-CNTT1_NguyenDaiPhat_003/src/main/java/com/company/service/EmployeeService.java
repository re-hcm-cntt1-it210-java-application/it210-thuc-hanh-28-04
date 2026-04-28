package com.company.service;

import com.company.model.Employee;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final List<Employee> list = new ArrayList<>();
    private final AtomicLong idGen = new AtomicLong(1);

    public List<Employee> findAll() {
        return list;
    }

    public void save(Employee e) {
        e.setId(idGen.getAndIncrement());
        list.add(e);
    }

    public Employee findById(Long id) {
        return list.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void update(Employee e) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(e.getId())) {
                list.set(i, e);
                return;
            }
        }
    }

    public void delete(Long id) {
        list.removeIf(e -> e.getId().equals(id));
    }

    public boolean isEmailDuplicate(String email, Long id) {
        return list.stream()
                .anyMatch(e -> e.getEmail().equalsIgnoreCase(email)
                        && (id == null || !e.getId().equals(id)));
    }

    public List<Employee> search(String keyword) {
        if (keyword == null || keyword.isEmpty()) return list;

        return list.stream()
                .filter(e -> e.getFullName().toLowerCase().contains(keyword.toLowerCase())
                        || e.getPosition().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}