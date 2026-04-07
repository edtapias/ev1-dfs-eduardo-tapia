package com.example.edu.ev1.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {


    @NotBlank(message = "Email obligatorio")
    @Email(message = "Debe tener formato de e-mail")
    private String email;

    @NotBlank(message = "La contraseña es obligatoria")
    private String password;
}
