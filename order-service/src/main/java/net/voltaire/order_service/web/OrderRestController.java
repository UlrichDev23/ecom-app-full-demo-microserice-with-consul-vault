package net.voltaire.order_service.web;

import lombok.AllArgsConstructor;
import net.voltaire.order_service.entities.Order;
import net.voltaire.order_service.model.Customer;
import net.voltaire.order_service.model.Product;
import net.voltaire.order_service.repositories.OrderRepository;
import net.voltaire.order_service.repositories.ProductItemsRepository;
import net.voltaire.order_service.service.CustomerRestClient;
import net.voltaire.order_service.service.ProductRestClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@EnableFeignClients
@RequestMapping("/api")
public class OrderRestController {
    private OrderRepository orderRepository;
    private ProductItemsRepository productItemsRepository;
    private CustomerRestClient customerRestClient;
    private ProductRestClient productRestClient;

    @GetMapping("/orders/{id}")
    public Order findOrderById(@PathVariable Long id){
        Order order = orderRepository.findById(id).get();
        Customer customer = customerRestClient.getCustomerById(order.getCustomerId());
        order.setCustomer(customer);
        order.getProductItems().forEach(pi->{
            Product product = productRestClient.getProductById(pi.getProductId());
            pi.setProduct(product);
        });
        return order;
    }
}
