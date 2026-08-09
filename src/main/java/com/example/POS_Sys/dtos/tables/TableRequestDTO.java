package com.example.POS_Sys.dtos.tables;

import com.example.POS_Sys.enums.TableStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TableRequestDTO {
    @NotBlank(message = "Table name is required")
    @Size(max = 50, message = "Table name must be exceed 50 characters")
    private String tablename;

    @NotNull(message = "Status is required")
    private TableStatus status = TableStatus.AVAILABLE;
}
