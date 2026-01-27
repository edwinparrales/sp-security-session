package co.epvtecnologia.bloge.repository;

import co.epvtecnologia.bloge.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {
}
