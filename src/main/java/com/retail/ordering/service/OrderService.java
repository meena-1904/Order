
package com.retail.ordering.service;

        import com.retail.ordering.entity.Order;
        import com.retail.ordering.entity.OrderItem;
        import com.retail.ordering.repository.OrderRepository;
        import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public Order placeOrder(Order order) {

        for (OrderItem item : order.getItems()) {
            item.setOrder(order); // VERY IMPORTANT
        }

        order.setStatus("PLACED");

        return repo.save(order);
    }
}
