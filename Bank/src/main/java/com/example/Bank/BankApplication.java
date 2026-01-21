package com.example.Bank;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BankApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankApplication.class, args);
	}
//    @Bean  is dont need call
//    public CommandLineRunner add(BankRepository bankRepository){
//        return args ->
//        {
//         Bank obj=new Bank(null,"Prasanth","ICIC0000001",1234567890);
//         bankRepository.save(obj);
//        };
//    }
}
