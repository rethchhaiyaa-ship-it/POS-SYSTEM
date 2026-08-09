package com.example.POS_Sys.dtos.tables;

import com.example.POS_Sys.enums.TableStatus;

import lombok.Data;

@Data
public class TableResponeDTO {
    private Long tableId;

    private String tablename;

    private TableStatus status;
}
