package com.muyun.vaadin.antd.demo.view.form;

import jakarta.validation.constraints.*;
import lombok.experimental.FieldNameConstants;

@FieldNameConstants(innerTypeName = "Field")
public class UserVo {

    @NotNull(message = "名字必填")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;


    @NotNull(message = "密码必填")
    @Size(min = 8, max = 50, message = "密码长度必须介于8和50")
    private String password;

    @NotNull(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 120, message = "Age must not exceed 120")
    private Integer age;

    @NotEmpty(message = "Address is required")
    private String address;

    private String phone;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "UserVo{" +
               "name='" + name + '\'' +
               ", password='" + password + '\'' +
               ", email='" + email + '\'' +
               ", age=" + age +
               ", address='" + address + '\'' +
               ", phone='" + phone + '\'' +
               '}';
    }

}
