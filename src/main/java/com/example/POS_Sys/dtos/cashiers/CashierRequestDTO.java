package com.example.POS_Sys.dtos.cashiers;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CashierRequestDTO {
    @NotBlank(message = "Cashier name is required")
    @Size(max = 100, message = "Cashier name must be under 100 characters")
    private String cashier_name;

    @NotBlank(message = "Cashier phone is required")
    @Size(max = 10, message = "Cashier phone number must be under 10 digits")
    private String cashier_phone;

    private String cashier_username;
}
