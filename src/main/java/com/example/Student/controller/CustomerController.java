package com.example.Student.controller;
import com.example.Student.dto.CustomerResponseDTO;
import com.example.Student.dto.CustomerRequestDTO;
import com.example.Student.model.Customer;
import com.example.Student.service.CustomerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class CustomerController {
    private final CustomerService customerService;
    public CustomerController( CustomerService customerService){
        this.customerService=customerService;
    }
    @PostMapping("/student")
    public CustomerResponseDTO postData(@RequestBody CustomerRequestDTO dto){
        return customerService.postData(dto);
    }
    @GetMapping("/student/{id}")
    public CustomerResponseDTO getData(@PathVariable int id){
        return  customerService.getData(id);
    }
    @GetMapping("/admin/{id}")
    public CustomerResponseDTO getDatawithPassword(@PathVariable int id){
        return  customerService.getDataWithPassword(id);
    }
}
