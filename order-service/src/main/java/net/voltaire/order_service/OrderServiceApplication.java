package net.voltaire.order_service;

import feign.Logger;
import net.voltaire.order_service.entities.Order;
import net.voltaire.order_service.entities.OrderStatus;
import net.voltaire.order_service.entities.ProductItems;
import net.voltaire.order_service.model.Customer;
import net.voltaire.order_service.model.Product;
import net.voltaire.order_service.repositories.OrderRepository;
import net.voltaire.order_service.repositories.ProductItemsRepository;
import net.voltaire.order_service.service.CustomerRestClient;
import net.voltaire.order_service.service.ProductRestClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class OrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class, args);

	}

	@Bean
	Logger.Level feignLoggerLevel() {
		return Logger.Level.FULL;
	}

	@Bean
	CommandLineRunner start(OrderRepository orderRepository,
							ProductItemsRepository productItemsRepository,
							CustomerRestClient customerRestClient,
							ProductRestClient productRestClient){
		return args -> {
			List<Customer> customers = customerRestClient.getAllCustomers().getContent().stream().toList();
			List<Product> products = productRestClient.getAllProducts().getContent().stream().toList();
			Random random = new Random();
			for (int i=1; i<=20; i++){
				Order order = Order.builder()
						.createdAt(new Date())
						.customerId(customers.get(random.nextInt(customers.size())).getId())
						.status(Math.random()>0.5? OrderStatus.DELIVERED:OrderStatus.PENDING)
						.build();
				orderRepository.save(order);

				for(int j=0; j < products.size(); j++){
					if(Math.random()>0.70){
						ProductItems productItem = ProductItems.builder()
								.productId(products.get(j).getId())
								.price(products.get(j).getPrice())
								.quantity(random.nextInt(20))
								.discount(Math.random())
								.order(order)
								.build();
						productItemsRepository.save(productItem);
					}


				}


			}

		};
	}

}
