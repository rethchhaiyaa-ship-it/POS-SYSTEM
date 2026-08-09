package com.example.POS_Sys.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@jakarta.persistence.Table(name = "tb_cashiers")
public class Cashier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100, message = "Cashier name must be exit under 100 character")
    private String cashier_name;

    @NotBlank
    @Size(max = 10, message = "Cashier phone number must be exit under 1o digit")
    private String cashier_phone;

    private String cashier_username;
}
