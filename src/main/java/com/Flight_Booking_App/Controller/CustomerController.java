package com.Flight_Booking_App.Controller;


import com.Flight_Booking_App.Entity.Customer;
import com.Flight_Booking_App.Payload.CustomerDto;
import com.Flight_Booking_App.Service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/customer")
public class CustomerController {

    private CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }


    //https://localhost:8080/api/v1/customer
    @PostMapping
    public ResponseEntity<CustomerDto> addCustomer(@RequestBody CustomerDto customerDto)
    {
        CustomerDto custDto=customerService.saveCustomer(customerDto);
        return new ResponseEntity<>(custDto , HttpStatus.CREATED);
    }



    // http://localhost:8080/api/v1/customer?id=1
    @DeleteMapping
    public String deleteCustomer(@RequestParam Long id)
    {
        customerService.deleteCustomerById(id);
        return "deleted";
    }


//    // http://localhost:8080/api/v1/customer/record/1
//    @DeleteMapping("/record/{id}")
//    public String deleteCustomer(@PathVariable Long id)
//    {
//        customerService.deleteCustomerById(id);
//        return "deleted";
//    }


    // http://localhost:8080/api/v1/customer/1
   @PutMapping("/{id}")
    public String updateCustomer(@PathVariable Long id, @RequestBody Customer customer)
   {
       customerService.updateCustomer(id,customer);
       return "done";
   }



   // http://localhost:8080/api/v1/customer?pageNo=0&pageSize=10&sortBy=name
  @GetMapping()
   public ResponseEntity<List<CustomerDto>> getAllCustomer(
           @RequestParam(defaultValue ="0",required = false) int pageNo,
           @RequestParam(defaultValue ="5",required = false) int pageSize,
           @RequestParam(defaultValue="id",required=false) String sortBy,
           @RequestParam(defaultValue="asc",required=false) String sortDir
  ) {

      List<CustomerDto> dtos = customerService.getAllCustomers(pageNo , pageSize , sortBy , sortDir);

      return new ResponseEntity<>(dtos,HttpStatus.OK);
  }
//
//   // http://localhost:8080/api/v1/customer/id/1
//    @GetMapping("/id/{id}")
//   public Customer getCustomerById(@PathVariable Long id) {
//
//        Customer customer = customerService.getCustomerById(id);
//        return customer;
//    }

}


