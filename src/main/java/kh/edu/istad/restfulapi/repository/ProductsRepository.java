package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductsRepository extends JpaRepository<Products,String> {
}
