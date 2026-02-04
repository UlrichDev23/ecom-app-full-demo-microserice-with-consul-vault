package net.voltaire.order_service.entities;

import org.springframework.data.rest.core.config.Projection;

import java.util.Date;

@Projection(name="fullOrder", types = Order.class)
public interface OrderProjection {
    Long getId();
    Date getcreatedAt();
    Long getCustomerId();
    OrderStatus getStatus();
}
