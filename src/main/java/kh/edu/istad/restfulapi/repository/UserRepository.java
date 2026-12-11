package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    UUID id(UUID id);

    //Derived query method  DQM
    //select exists ( select 1 from user where usename = ? )
    boolean existsByUsername (String username);

    Optional<User> findByUsername (String username);

    List<User> findByFullnameStartsWithIgnoreCase (String fullname);

    List<User> findByFullnameContainsIgnoreCase (String fullname);
}
