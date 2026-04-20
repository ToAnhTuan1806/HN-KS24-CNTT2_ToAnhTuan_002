package com.example.hck_002.model;

import jakarta.validation.constraints.*;

public class Employee {
    @NotEmpty(message = "Ma nhan vien khong duoc trung")
    private Long id;
    @NotNull(message = "Ten khong duoc de trong")
    @Size(min = 5, max = 50, message = "Ten phai co do dai toi thieu 5 ky tu, toi da 50 ky tu")
    private String fullName;
    @NotNull(message = "Vi tri khong duoc de trong")
    private String position;

    @Min(value= 0, message = "Luong phai > 0")
    private Double salary;
    private String avatar;

    public Employee() {
    }

    public Employee(Long id, String fullName, String position, Double salary, String avatar) {
        this.id = id;
        this.fullName = fullName;
        this.position = position;
        this.salary = salary;
        this.avatar = avatar;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}
