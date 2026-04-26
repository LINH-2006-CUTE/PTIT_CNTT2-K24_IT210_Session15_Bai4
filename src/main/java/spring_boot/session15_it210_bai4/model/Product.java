package spring_boot.session15_it210_bai4.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_name", nullable = false, length = 100)
    private String productName;

    @Column(name = "category_name", nullable = false, length = 100)
    private String categoryName;

    @Column(name = "price", nullable = false)
    private Double price;

    @Column(name = "status", length = 50)
    private String status;
}