package com.company.model;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class Employee {

    private Long id;

    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 5, max = 100, message = "Họ tên từ 5-100 ký tự")
    @Pattern(regexp = "^[^0-9]*$", message = "Họ tên không được chứa số")
    private String fullName;

    @NotBlank(message = "Chức vụ không được để trống")
    @Pattern(regexp = "^(Trưởng phòng|Nhân viên|Thực tập sinh)$",
            message = "Chức vụ không hợp lệ")
    private String position;

    @NotNull(message = "Lương không được để trống")
    @Min(value = 3, message = "Lương >= 3 triệu")
    @Max(value = 100, message = "Lương <= 100 triệu")
    private Double salary;

    @NotNull(message = "Ngày vào làm không được để trống")
    @PastOrPresent(message = "Ngày không được lớn hơn hiện tại")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate hireDate;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    private String email;

    // getter setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }

    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}