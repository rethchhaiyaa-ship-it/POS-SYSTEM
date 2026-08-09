package com.example.POS_Sys.dtos.orders;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.POS_Sys.enums.OrderStatus;

import lombok.Data;

@Data
public class OrderResponeDTO {
    private Long id;

    private Long tableId;

    private String tableName;

    private Long cashierId;

    private String cashierName;

    private OrderStatus status;

    private LocalDateTime orderDate;

    private BigDecimal totalAmount;
}
