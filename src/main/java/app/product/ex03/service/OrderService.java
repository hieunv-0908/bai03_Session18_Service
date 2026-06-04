package app.product.ex03.service;

import app.product.ex03.model.dto.*;
import app.product.ex03.model.entity.Order;
import app.product.ex03.model.entity.OrderItem;
import app.product.ex03.model.entity.Product;
import app.product.ex03.model.entity.User;
import app.product.ex03.repository.OrderRepository;
import app.product.ex03.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;


    public OrderResponseDTO createOrder(User customer, OrderRequestDTO orderRequest) {
        if (orderRequest.getItems() == null || orderRequest.getItems().isEmpty()) {
            throw new IllegalArgumentException("Đơn hàng phải chứa ít nhất một sản phẩm");
        }

        Order order = new Order();
        order.setUser(customer);
        order.setCreatedDate(LocalDateTime.now());
        order.setStatus(Order.OrderStatus.PENDING);

        BigDecimal totalMoney = BigDecimal.ZERO;
        Set<OrderItem> items = new HashSet<>();

        for (OrderItemRequestDTO itemRequest : orderRequest.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại: " + itemRequest.getProductId()));

            if (itemRequest.getQuantity() <= 0) {
                throw new IllegalArgumentException("Số lượng phải lớn hơn 0");
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setPriceBuy(product.getPrice());

            BigDecimal itemTotal = product.getPrice().multiply(new BigDecimal(itemRequest.getQuantity()));
            totalMoney = totalMoney.add(itemTotal);

            items.add(orderItem);
        }

        order.setItems(items);
        order.setTotalMoney(totalMoney);

        Order savedOrder = orderRepository.save(order);
        return convertToResponseDTO(savedOrder);
    }

    public List<OrderResponseDTO> getCustomerOrderHistory(User customer) {
        List<Order> orders = orderRepository.findByUserOrderByCreatedDateDesc(customer);
        return orders.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }

    public List<OrderResponseDTO> getAllOrders() {
        List<Order> orders = orderRepository.findAllByOrderByCreatedDateDesc();
        return orders.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }

    public OrderResponseDTO getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Đơn hàng không tồn tại"));
        return convertToResponseDTO(order);
    }

    public OrderResponseDTO getOrderByIdAndUser(Long orderId, User user) {
        Order order = orderRepository.findByIdAndUser(orderId, user)
                .orElseThrow(() -> new RuntimeException("Đơn hàng không tồn tại hoặc bạn không có quyền truy cập"));
        return convertToResponseDTO(order);
    }

    public OrderResponseDTO updateOrderStatus(Long orderId, Order.OrderStatus newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Đơn hàng không tồn tại"));

        order.setStatus(newStatus);
        order.setUpdatedDate(LocalDateTime.now());

        Order updatedOrder = orderRepository.save(order);
        return convertToResponseDTO(updatedOrder);
    }

    private OrderResponseDTO convertToResponseDTO(Order order) {
        List<OrderItemDTO> itemDTOs = order.getItems().stream()
                .map(item -> OrderItemDTO.builder()
                        .id(item.getId())
                        .productId(item.getProduct().getId())
                        .productName(item.getProduct().getName())
                        .quantity(item.getQuantity())
                        .priceBuy(item.getPriceBuy())
                        .totalPrice(item.getPriceBuy().multiply(new BigDecimal(item.getQuantity())))
                        .build())
                .collect(Collectors.toList());

        return OrderResponseDTO.builder()
                .id(order.getId())
                .userId(order.getUser().getId())
                .userName(order.getUser().getUsername())
                .createdDate(order.getCreatedDate())
                .updatedDate(order.getUpdatedDate())
                .status(order.getStatus())
                .totalMoney(order.getTotalMoney())
                .items(itemDTOs)
                .build();
    }
}

