package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRespository extends JpaRepository<Customer , Integer> {
}
