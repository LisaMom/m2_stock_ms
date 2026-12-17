package kh.edu.istad.stockms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;


@Getter
@Setter
@Entity
@Table(name = "suppliers")
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)

    private UUID id;
    @Column(unique = true, nullable = false, length = 50)
    private String name;
    @Column(unique = true, nullable = false, length = 12)
    private String phoneNumber;
    @Column(unique = true, nullable = false, length = 30)
    private String email;
    @Column(length = 100)
    private String address;
    @Column(nullable = false)
    private Instant creationAt;
    private Instant updateAt;

    @OneToMany(mappedBy = "supplier")
    private List<Product> products;
}
