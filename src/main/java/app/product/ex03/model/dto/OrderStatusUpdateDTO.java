package app.product.ex03.model.dto;

import app.product.ex03.model.entity.Order;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderStatusUpdateDTO {
    @NotNull(message = "Trạng thái không được trống")
    private Order.OrderStatus status;
}

