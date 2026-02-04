package net.voltaire.order_service.service;

import net.voltaire.order_service.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "customer-service")
public interface CustomerRestClient {
    @GetMapping("/customers")
    PagedModel<Customer> getAllCustomers();
    @GetMapping("/customers/{id}")
    Customer getCustomerById(@PathVariable Long id);
}
