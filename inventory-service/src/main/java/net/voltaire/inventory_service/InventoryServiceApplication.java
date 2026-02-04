package net.voltaire.inventory_service;

import net.voltaire.inventory_service.entities.Product;
import net.voltaire.inventory_service.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Random;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);

	}

	@Bean
	CommandLineRunner start(ProductRepository productRepository){
		return args -> {
			for(int i=1; i<=10; i++){
				productRepository.saveAll(List.of(
					Product.builder().name("Computer "+i).price(Math.random()*1000)
							.quantity(1+new Random().nextInt(20))
							.build()
				));
			}
		};
	}

}
