package spring_boot.session15_it210_bai4.repository;

import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying(clearAutomatically = true)
    @Transactional
    @Query("UPDATE Product p SET p.price = p.price * (1 - :discount / 100) " +
            "WHERE p.categoryName = :catName AND p.status = 'ACTIVE'")
    int updatePriceByCategory(@Param("catName") String catName, @Param("discount") double discount);
    boolean existsByCategoryName(String catName);
}