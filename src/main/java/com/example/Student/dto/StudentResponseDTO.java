package com.example.Student.dto;

public class StudentResponseDTO {
    private String name;
    private int age;
    private int id;

    public StudentResponseDTO(String name, int age, int id){
        this.name=name;
        this.age=age;
        this.id=id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getId() {
        return id;
    }
}
// constructor is created because we have to cretae object of this and validtate data.
// only getter is used here because this responseDto is used to read or get data from Student model(entity) object.