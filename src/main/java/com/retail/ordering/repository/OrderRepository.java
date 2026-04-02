
package com.retail.ordering.repository;

        import com.retail.ordering.entity.Order;
        import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}