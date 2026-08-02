package com.example.POS_Sys.models;
  
import com.example.POS_Sys.enums.TableStatus;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.persistence.GenerationType;
import lombok.Data;

@Data
@Entity
@jakarta.persistence.Table(name = "tb_table")

public class Table {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "table_id")
    private Long tableId;

    @NotBlank
    @Size(max = 50, message = "Table name must be exeed 50 Characters")
    @Column(name = "table_name", nullable = false, length = 50)
    private String tablename;

    @NotNull(message = "status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TableStatus status = TableStatus.AVAILABLE;

}