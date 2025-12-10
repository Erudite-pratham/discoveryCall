package com.consultadd.discoveryCall.dto.auth;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateUserDto {

    @NotBlank(message = "Name of the user cannot be blank")
    @Size(min = 3, max = 10, message = "Number of characters in name should be in the range: [3,10]")
    private String name;

    @NotBlank(message = "Email of the user cannot be blank")
    @Email(message = "Email should be a valid email")
    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@consultadd\\.com$",
            message = "Email must be a valid Consultadd email ending with @consultadd.com"
    )
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters")
    private String password;

    @NotNull(message = "EmployeeId of the user cannot be blank")
    private Integer employeeId;
}

