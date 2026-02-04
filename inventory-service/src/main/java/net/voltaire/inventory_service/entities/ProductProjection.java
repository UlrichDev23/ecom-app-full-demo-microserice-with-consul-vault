package net.voltaire.inventory_service.entities;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "fullProduct", types=Product.class)
public interface ProductProjection {
    int getId();
    String getName();
    double getPrice();
    int getQuantity();

}
