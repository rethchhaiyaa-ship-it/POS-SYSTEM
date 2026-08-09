package com.example.POS_Sys.dtos.cashiers;

import lombok.Data;

@Data
public class CashierResponeDTO {
    private Long id;

    private String cashier_name;

    private String cashier_phone;

    private String cashier_username;
}
