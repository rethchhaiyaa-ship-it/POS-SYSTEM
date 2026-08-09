package com.example.POS_Sys.dtos.orders;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequestDTO {
    @NotNull(message = "Table is required")
    private Long tableId;

    @NotNull(message = "Cashier is required")
    private Long cashierId;
}
