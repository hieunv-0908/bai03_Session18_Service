package app.product.ex03.model.dto;

import app.product.ex03.model.entity.Order;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponseDTO {
    private Long id;
    private Long userId;
    private String userName;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    private Order.OrderStatus status;
    private BigDecimal totalMoney;
    private List<OrderItemDTO> items;
}

