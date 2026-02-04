package net.voltaire.order_service.service;

import net.voltaire.order_service.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="inventory-service")
public interface ProductRestClient {
    @GetMapping("/products?projection=fullProduct")
    PagedModel<Product> getAllProducts();
    @GetMapping("/products/{id}?projection=fullProduct")
    Product getProductById(@PathVariable Long id);

}
