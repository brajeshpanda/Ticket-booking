package com.Flight_Booking_App.Service;


import com.Flight_Booking_App.Entity.Customer;
import com.Flight_Booking_App.Exception.ResourceNotFound;
import com.Flight_Booking_App.Payload.CustomerDto;
import com.Flight_Booking_App.Repository.CustomerRepository;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    private CustomerRepository customerRepository;
    private ModelMapper modelMapper;

    public CustomerService(CustomerRepository customerRepository, ModelMapper modelMapper) {
        this.customerRepository = customerRepository;
        this.modelMapper = modelMapper;
    }


    public  CustomerDto saveCustomer(CustomerDto customerDto)
    {
        // Convert Dto to Entity
//        Customer customer = new Customer();
//        customer.setName(customerDto.getName());
//        customer.setEmailId(customerDto.getEmailId());
//        customer.setMobile(customerDto.getMobile());
//        customer.setPassword(customerDto.getPassword());

        Customer customer=convertDtoToEntity(customerDto);
        Customer savedCust = customerRepository.save(customer);



        // Convert Entity to Dto
//        CustomerDto custDto = new CustomerDto();
//        custDto.setName(savedCust.getName());
//        custDto.setEmailId(savedCust.getEmailId());
//        custDto.setMobile(savedCust.getMobile());
//        custDto.setPassword(savedCust.getPassword());

        CustomerDto customerDto1 = convertEntityToDto(savedCust);

        return customerDto1;
    }

    public void deleteCustomerById(Long id) {
        customerRepository.deleteById(id);
    }

    public void updateCustomer(Long id, Customer customer) {

        Optional<Customer> optionalCustomer =customerRepository.findById(id);

        Customer cust1 = optionalCustomer.get();
        cust1.setName(customer.getName());
        cust1.setEmailId(customer.getEmailId());
        cust1.setMobile(customer.getMobile());
        cust1.setPassword(customer.getPassword());
        customerRepository.save(cust1);

    }


    public List<CustomerDto> getAllCustomers(int pageNo, int pageSize, String sortBy, String sortDir) {


        //use Ternary Operator

        Sort sort= sortDir.equalsIgnoreCase("asc")? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        //String x=condition?val1:val2;

        Pageable page = PageRequest.of(pageNo, pageSize , sort);

        Page<Customer> records=customerRepository.findAll(page);

        List<Customer> customers=records.getContent();


        List<CustomerDto> customerDtos = customers.stream().map(r -> convertEntityToDto(r)).collect(Collectors.toList());



//        System.out.println(page.getPageNumber());
//        System.out.println(page.getPageSize());
//        System.out.println(records.getTotalPages());
//        System.out.println(records.getTotalElements());
//        System.out.println(records.isFirst());
//        System.out.println(records.isLast());
//        System.out.println(records.getNumber());

        return customerDtos;

    }

//    public Customer getCustomerById(Long id) {
//
//        Optional<Customer> optionalCustomer =customerRepository.findById(id);
//        Customer cust1 = optionalCustomer.get();
//        return cust1;
//
//
//
//    }

    public Customer getCustomerById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFound("record not found :"+id)
                );

        return customer;


    }


    Customer convertDtoToEntity(CustomerDto customerDto)
    {
        Customer customer = modelMapper.map(customerDto, Customer.class);
        return customer;

    }

    CustomerDto convertEntityToDto(Customer customer)
    {
        CustomerDto customerDto=modelMapper.map(customer , CustomerDto.class);

        return customerDto;

    }
}
