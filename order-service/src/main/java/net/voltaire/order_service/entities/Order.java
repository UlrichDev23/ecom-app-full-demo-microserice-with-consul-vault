package net.voltaire.order_service.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.voltaire.order_service.model.Customer;

import java.util.Date;
import java.util.List;
@Entity
@NoArgsConstructor @AllArgsConstructor @Data @Builder
@Table(name = "Orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date createdAt;
    private Long customerId;
    private OrderStatus status;
    @OneToMany(mappedBy = "order")
    private List<ProductItems> productItems;
    @Transient
    private Customer customer;

    public double getTotal(){
        double somme=0;
        for(ProductItems pi:productItems){
            somme+=pi.getAmount();
        }
        return somme;
    }
}
