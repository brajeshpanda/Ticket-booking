package com.Flight_Booking_App;

import com.Flight_Booking_App.Controller.CustomerController;
import com.Flight_Booking_App.Entity.Customer;
import com.Flight_Booking_App.Payload.CustomerDto;
import com.Flight_Booking_App.Service.CustomerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
// Correct imports
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CustomerController.class)
public class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean  // Fixed annotation
    private CustomerService customerService;



    @Test
    void createCustomer_returns201_and_body() throws Exception {

        when(customerService.saveCustomer(any(CustomerDto.class))).thenReturn(new CustomerDto(1L , "Bob" ,"bob@example.com" , "1234567890" , "secure123" ));

        mockMvc.perform(post("/api/v1/customer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Bob\",\"emailId\":\"bob@example.com\",\"mobile\":\"1234567890\",\"password\":\"secure123\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Bob"))
                .andExpect(jsonPath("$.emailId").value("bob@example.com"))
                .andExpect(jsonPath("$.mobile").value("1234567890"))
                .andExpect(jsonPath("$.password").value("secure123"));
    }

    @Test
    void getCustomer_found_returns200() throws Exception {
        // Mock the service response
        when(customerService.getCustomerById(1L)).thenReturn(
                new Customer(1L, "brajesh", "brajeshpanda97@gmail.com", "7008907108", "bp@123")
        );

        mockMvc.perform(get("/api/v1/customer/id/{id}", 1L))  // Match your endpoint pattern
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("brajesh"))
                .andExpect(jsonPath("$.emailId").value("brajeshpanda97@gmail.com"))
                .andExpect(jsonPath("$.mobile").value("7008907108"))
                .andExpect(jsonPath("$.password").value("bp@123"));
    }
    @Test
    void getCustomer_notFound_returns404() throws Exception {
        when(customerService.getCustomerById(99L)).thenReturn(null);

        mockMvc.perform(get("/api/v1/customer/id/{id}", 99L))
                .andExpect(status().isNotFound());
    }
    @Test
    void deleteCustomer_returns204_whenDeleted() throws Exception {
        when(customerService.deleteCustomerById(12L)).thenReturn(true);

        mockMvc.perform(delete("/api/v1/customer/{id}", 12L))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteCustomer_returns404_whenMissing() throws Exception {
        when(customerService.deleteCustomerById(13L)).thenReturn(false);

        mockMvc.perform(delete("/api/v1/customer/{id}", 13L))
                .andExpect(status().isNotFound());

    }
    @Test
    void updateCustomer_found_returns200() throws Exception {
        when(customerService.updateCustomer(eq(5L), any(Customer.class)))
                .thenReturn(Optional.of(new Customer(5L, "Charlie", "charlie@example.com", "5555555555", "pass123")));

        mockMvc.perform(put("/api/v1/customer/{id}", 5L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Charlie\",\"emailId\":\"charlie@example.com\",\"mobile\":\"5555555555\",\"password\":\"pass123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(5))
                .andExpect(jsonPath("$.name").value("Charlie"))
                .andExpect(jsonPath("$.emailId").value("charlie@example.com"))
                .andExpect(jsonPath("$.mobile").value("5555555555"))
                .andExpect(jsonPath("$.password").value("pass123"));
    }

    @Test
    void updateCustomer_notFound_returns404() throws Exception {
        when(customerService.updateCustomer(eq(6L), any(Customer.class)))
                .thenReturn(Optional.empty());

        mockMvc.perform(put("/api/v1/customer/{id}", 6L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"X\",\"emailId\":\"x@example.com\",\"mobile\":\"6666666666\",\"password\":\"pass456\"}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getAllCustomers_withDefaultParams_returnsCustomers() throws Exception {
        // Mock data
        CustomerDto customer1 = new CustomerDto(1L, "Alice", "alice@example.com", "1234567890", "pass123");
        CustomerDto customer2 = new CustomerDto(2L, "Bob", "bob@example.com", "0987654321", "pass456");

        when(customerService.getAllCustomers(0, 5, "id", "asc"))
                .thenReturn(Arrays.asList(customer1, customer2));

        mockMvc.perform(get("/api/v1/customer"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Alice"))
                .andExpect(jsonPath("$[0].emailId").value("alice@example.com"))
                .andExpect(jsonPath("$[0].mobile").value("1234567890"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].name").value("Bob"))
                .andExpect(jsonPath("$[1].emailId").value("bob@example.com"))
                .andExpect(jsonPath("$[1].mobile").value("0987654321"));
    }

    @Test
    void getAllCustomers_withCustomParams_returnsCustomers() throws Exception {
        CustomerDto customer1 = new CustomerDto(3L, "Charlie", "charlie@example.com", "5555555555", "pass789");

        when(customerService.getAllCustomers(1, 10, "name", "desc"))
                .thenReturn(Arrays.asList(customer1));

        mockMvc.perform(get("/api/v1/customer")
                        .param("pageNo", "1")
                        .param("pageSize", "10")
                        .param("sortBy", "name")
                        .param("sortDir", "desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(3))
                .andExpect(jsonPath("$[0].name").value("Charlie"))
                .andExpect(jsonPath("$[0].emailId").value("charlie@example.com"))
                .andExpect(jsonPath("$[0].mobile").value("5555555555"));
    }

    @Test
    void getAllCustomers_emptyList_returnsOkWithEmptyArray() throws Exception {
        when(customerService.getAllCustomers(0, 5, "id", "asc"))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/v1/customer"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void getAllCustomers_withPartialParams_usesDefaults() throws Exception {
        CustomerDto customer1 = new CustomerDto(1L, "Alice", "alice@example.com", "1234567890", "pass123");

        when(customerService.getAllCustomers(2, 5, "id", "asc"))
                .thenReturn(Arrays.asList(customer1));

        mockMvc.perform(get("/api/v1/customer")
                        .param("pageNo", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Alice"));
    }

}
