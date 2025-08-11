package com.jkcrackers.jkcrackers.Repository;

import com.jkcrackers.jkcrackers.Entity.ProductInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

/**
 * Repository interface for managing {@link ProductInfo} entities.
 * This interface extends {@link JpaRepository} to provide CRUD operations
 * and custom query methods for the {@link ProductInfo} entity.
 */
@Repository
public interface IProductInfo extends JpaRepository<ProductInfo, UUID> {

}
