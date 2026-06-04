package app.product.ex03.repository;

import app.product.ex03.model.entity.Order;
import app.product.ex03.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserOrderByCreatedDateDesc(User user);
    List<Order> findAllByOrderByCreatedDateDesc();
    Optional<Order> findByIdAndUser(Long id, User user);
}

