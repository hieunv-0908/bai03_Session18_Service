package app.product.ex03.model.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequestDTO {
    @NotEmpty(message = "Danh sách sản phẩm không được trống")
    private List<OrderItemRequestDTO> items;
}

