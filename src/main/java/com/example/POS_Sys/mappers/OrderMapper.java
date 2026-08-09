package com.example.POS_Sys.mappers;

import org.springframework.stereotype.Component;

import com.example.POS_Sys.dtos.orders.OrderRequestDTO;
import com.example.POS_Sys.dtos.orders.OrderResponeDTO;
import com.example.POS_Sys.models.Cashier;
import com.example.POS_Sys.models.Order;
import com.example.POS_Sys.models.Table;
import com.example.POS_Sys.repositories.CashierRepository;
import com.example.POS_Sys.repositories.TableRepository;

import jakarta.persistence.EntityNotFoundException;

@Component
public class OrderMapper {
    private final TableRepository tableRepository;
    private final CashierRepository cashierRepository;

    public OrderMapper(TableRepository tableRepository, CashierRepository cashierRepository){
        this.tableRepository = tableRepository;
        this.cashierRepository = cashierRepository;
    }

    public Order toEntity(OrderRequestDTO dto){
        Order order = new Order();

        order.setTable(resolveTable(dto.getTableId()));
        order.setCashier(resolveCashier(dto.getCashierId()));

        return order;
    }

    public OrderResponeDTO toResponse(Order order){
        OrderResponeDTO dto = new OrderResponeDTO();

        dto.setId(order.getId());
        dto.setTableId(order.getTable().getTableId());
        dto.setTableName(order.getTable().getTablename());
        dto.setCashierId(order.getCashier().getId());
        dto.setCashierName(order.getCashier().getCashier_name());
        dto.setStatus(order.getStatus());
        dto.setOrderDate(order.getOrderDate());
        dto.setTotalAmount(order.getTotalAmount());

        return dto;
    }

    private Table resolveTable(Long tableId){
        return tableRepository.findById(tableId)
                .orElseThrow(() -> new EntityNotFoundException("Table not found"));
    }

    private Cashier resolveCashier(Long cashierId){
        return cashierRepository.findById(cashierId)
                .orElseThrow(() -> new EntityNotFoundException("Cashier not found"));
    }
}
