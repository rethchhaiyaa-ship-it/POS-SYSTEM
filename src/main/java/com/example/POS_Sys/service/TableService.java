package com.example.POS_Sys.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.POS_Sys.dtos.tables.TableRequestDTO;
import com.example.POS_Sys.dtos.tables.TableResponeDTO;
import com.example.POS_Sys.mappers.TableMapper;
import com.example.POS_Sys.models.Table;
import com.example.POS_Sys.repositories.TableRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class TableService {

    private final TableRepository tableRepository;
    private final TableMapper tableMapper;

    public TableService(TableRepository tableRepository, TableMapper tableMapper){
        this.tableRepository = tableRepository;
        this.tableMapper = tableMapper;
    }

    public List<TableResponeDTO> getAll(){
        return tableRepository.findAll().stream()
                .map(tableMapper::toResponse)
                .toList();
    }

    public TableResponeDTO getOne(Long id){
        Table table = tableRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Table not found"));
        return tableMapper.toResponse(table);
    }

    public TableResponeDTO create(TableRequestDTO dto){
        Table table = tableMapper.toEntity(dto);
        return tableMapper.toResponse(tableRepository.save(table));
    }

    public TableResponeDTO update(Long id, TableRequestDTO dto){
        if(!tableRepository.existsById(id)){
            throw new EntityNotFoundException("Table not found");
        }
        Table table = tableMapper.toEntity(dto);
        table.setTableId(id);
        return tableMapper.toResponse(tableRepository.save(table));
    }

    public void delete(Long id){
        if(!tableRepository.existsById(id)){
            throw new EntityNotFoundException("Table not found");
        }
        tableRepository.deleteById(id);
    }
}
