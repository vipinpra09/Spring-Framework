package org.example.springcruddemo.dto;

import jakarta.validation.constraints.NotBlank;

public class StuReqDto {
    @NotBlank(message = "name can't be empty")
    private String name;
    @NotBlank(message = "Age can't be empty")
    private int age;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

}
