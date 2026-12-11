package kh.edu.istad.restfulapi.model;

import jakarta.persistence.*;
import lombok.Generated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table (name = "m1_Customers")

public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true , nullable = false  , length = 60)
    private String email;

    @Column(unique = true , nullable = false  , length = 12)
    private Integer phoneNumber;

    @Column(nullable = false)
    private boolean isDeleted;
}

