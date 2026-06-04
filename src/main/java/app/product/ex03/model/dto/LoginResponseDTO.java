package app.product.ex03.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponseDTO {
    private Long id;
    private String username;
    private String fullName;
    private String email;
    private String role;
    private String message;
}

