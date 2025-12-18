package com.example.Student.dto;

public class StudentRequestDTO {
    private String name;
    private int age;

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

//Did not created id as id is not comming from client
// Did not created constructore as Spring creates object for StudentRequestDTo
// created setter and getter methods as setter method is used to fill the object created by spring and getter is to read value from the object and fill the Student model