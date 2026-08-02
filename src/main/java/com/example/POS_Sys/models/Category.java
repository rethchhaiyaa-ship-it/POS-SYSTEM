package com.example.POS_Sys.models;

// import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Category {
    private Long id;
    @NotBlank
    @Size(max = 100, message = "Category must not exit more than 100 character")
    private String category_name;

    //if no lombook library use method set & get
    // public void setCategory(String category){
    //     this.category_name = category;
    // }

    // public String getCategory(){
    //     return this.category_name;
    // }
}
