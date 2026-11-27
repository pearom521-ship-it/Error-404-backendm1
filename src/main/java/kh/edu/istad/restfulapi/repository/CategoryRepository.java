package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
}