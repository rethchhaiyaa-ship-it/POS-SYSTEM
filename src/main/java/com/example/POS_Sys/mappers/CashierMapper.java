package com.example.POS_Sys.mappers;

import org.springframework.stereotype.Component;

import com.example.POS_Sys.dtos.cashiers.CashierRequestDTO;
import com.example.POS_Sys.dtos.cashiers.CashierResponeDTO;
import com.example.POS_Sys.models.Cashier;

@Component
public class CashierMapper {

    public Cashier toEntity(CashierRequestDTO dto){
        Cashier cashier = new Cashier();

        cashier.setCashier_name(dto.getCashier_name());
        cashier.setCashier_phone(dto.getCashier_phone());
        cashier.setCashier_username(dto.getCashier_username());

        return cashier;
    }

    public CashierResponeDTO toResponse(Cashier cashier){
        CashierResponeDTO dto = new CashierResponeDTO();

        dto.setId(cashier.getId());
        dto.setCashier_name(cashier.getCashier_name());
        dto.setCashier_phone(cashier.getCashier_phone());
        dto.setCashier_username(cashier.getCashier_username());

        return dto;
    }
}
