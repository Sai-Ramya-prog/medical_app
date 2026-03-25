package com.Dapp.medical_service_app;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.CrossOrigin;

@SpringBootApplication
//@CrossOrigin(origins = "http://localhost:3000") // Adjust for your frontend URL

public class MedicalServiceAppApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(MedicalServiceAppApplication.class, args);


	}

}
