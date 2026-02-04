package net.voltaire.order_service.repositories;

import net.voltaire.order_service.entities.ProductItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface ProductItemsRepository extends JpaRepository<ProductItems, Long> {
}
