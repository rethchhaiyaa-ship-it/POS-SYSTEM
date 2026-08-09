package com.example.POS_Sys.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.POS_Sys.dtos.cashiers.CashierRequestDTO;
import com.example.POS_Sys.dtos.cashiers.CashierResponeDTO;
import com.example.POS_Sys.mappers.CashierMapper;
import com.example.POS_Sys.models.Cashier;
import com.example.POS_Sys.repositories.CashierRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CashierService {

    private final CashierRepository cashierRepository;
    private final CashierMapper cashierMapper;

    public CashierService(CashierRepository cashierRepository, CashierMapper cashierMapper){
        this.cashierRepository = cashierRepository;
        this.cashierMapper = cashierMapper;
    }

    public List<CashierResponeDTO> getAll(){
        return cashierRepository.findAll().stream()
                .map(cashierMapper::toResponse)
                .toList();
    }

    public CashierResponeDTO getOne(Long id){
        Cashier cashier = cashierRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cashier not found"));
        return cashierMapper.toResponse(cashier);
    }

    public CashierResponeDTO create(CashierRequestDTO dto){
        Cashier cashier = cashierMapper.toEntity(dto);
        return cashierMapper.toResponse(cashierRepository.save(cashier));
    }

    public CashierResponeDTO update(Long id, CashierRequestDTO dto){
        if(!cashierRepository.existsById(id)){
            throw new EntityNotFoundException("Cashier not found");
        }
        Cashier cashier = cashierMapper.toEntity(dto);
        cashier.setId(id);
        return cashierMapper.toResponse(cashierRepository.save(cashier));
    }

    public void delete(Long id){
        if(!cashierRepository.existsById(id)){
            throw new EntityNotFoundException("Cashier not found");
        }
        cashierRepository.deleteById(id);
    }
}
