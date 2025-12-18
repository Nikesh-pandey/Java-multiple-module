package com.example.Student.service;
import com.example.Student.dto.CustomerResponseDTO;
import com.example.Student.dto.CustomerRequestDTO;
import com.example.Student.model.Customer;
import com.example.Student.model.Student;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;


@Service
public class CustomerService {
    private Map<Integer, Customer> db= new HashMap<>();
private int nextid=1;
public CustomerResponseDTO postData(CustomerRequestDTO dto){
    Customer customer= new Customer(dto.getName(), dto.getEmail(), dto.getPassword(), nextid++);
    db.put(customer.getId(),customer);
    System.out.println(db);
    return new CustomerResponseDTO(customer.getName(), customer.getEmail(), customer.getId());
}
public CustomerResponseDTO getData(int id){
   Customer customer=db.get(id);
   if(customer==null) return null;
    return new CustomerResponseDTO(customer.getName(), customer.getEmail(), customer.getId());

}
    public CustomerResponseDTO getDataWithPassword(int id){
        Customer customer=db.get(id);
        if(customer==null) return null;
return new CustomerResponseDTO(customer.getName(), customer.getEmail(),customer.getPassword(), customer.getId());
    }


}
