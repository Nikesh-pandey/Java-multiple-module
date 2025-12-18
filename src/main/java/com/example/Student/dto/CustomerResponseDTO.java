package com.example.Student.dto;

public class CustomerResponseDTO {
    private String name;
    private String email;
    private String password;
private int id;

    public CustomerResponseDTO(String name, String email,int id){
        this.name=name;
        this.email=email;
        this.id=id;
    }

    public CustomerResponseDTO(String name, String email,String password,int id ){
        this.name=name;
        this.email=email;
        this.password=password;
        this.id=id;

    }


    public String getName() {
        return name;
    }
    public String getEmail(){
        return  email;
    }
    public int getId() {
        return id;
    }

    public String getPassword(){
        return password;
    }
}
