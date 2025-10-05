package vn.iotstar.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.iotstar.demo.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
