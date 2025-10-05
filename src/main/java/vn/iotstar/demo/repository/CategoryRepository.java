package vn.iotstar.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.iotstar.demo.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
