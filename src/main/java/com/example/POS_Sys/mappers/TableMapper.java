package com.example.POS_Sys.mappers;

import org.springframework.stereotype.Component;

import com.example.POS_Sys.dtos.tables.TableRequestDTO;
import com.example.POS_Sys.dtos.tables.TableResponeDTO;
import com.example.POS_Sys.models.Table;

@Component
public class TableMapper {

    public Table toEntity(TableRequestDTO dto){
        Table table = new Table();

        table.setTablename(dto.getTablename());
        table.setStatus(dto.getStatus());

        return table;
    }

    public TableResponeDTO toResponse(Table table){
        TableResponeDTO dto = new TableResponeDTO();

        dto.setTableId(table.getTableId());
        dto.setTablename(table.getTablename());
        dto.setStatus(table.getStatus());

        return dto;
    }
}
