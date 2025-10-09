package com.Flight_Booking_App.Config;


import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {


    @Bean
    public ModelMapper getModelMapper() {
        return new ModelMapper();
    }
}
