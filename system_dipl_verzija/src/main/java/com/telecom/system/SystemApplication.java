package com.telecom.system;

import com.telecom.system.Mediation.service.MediationService;
import com.telecom.system.Mediation.service.MediationServiceImpl;
import jakarta.el.BeanNameResolver;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SystemApplication {

	public static void main(String[] args)
    {
        System.out.println("Telecom System - Bosko Tomicevic");

		SpringApplication.run(SystemApplication.class, args);
	}

}
