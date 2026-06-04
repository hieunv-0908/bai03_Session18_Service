package app.product.ex03.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequestDTO {
    @NotBlank(message = "Username không được trống")
    private String username;

    @NotBlank(message = "Mật khẩu không được trống")
    private String password;
}

