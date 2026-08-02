package com.example.POS_Sys.controller;

import java.lang.foreign.Linker.Option;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.ObjIntConsumer;

import org.antlr.v4.runtime.misc.ObjectEqualityComparator;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.POS_Sys.models.Table;
import com.example.POS_Sys.repositories.TableRepository;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;


@RequestMapping("/table")
@RestController
@Tag(name = "Tbale", description = "Mange dining table")
public class TableController {

    private final TableRepository tableRepository;

    public TableController(TableRepository tableRepository){
        this.tableRepository = tableRepository;
    }
    
    @GetMapping
    public Map<String, Object> getall(){
        Map<String, Object> respone = new HashMap<>();
        respone.put("status", "Success");
        respone.put("data", tableRepository.findAll());

        return respone;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getOne(@PathVariable Long id){
        Optional<Table> found = tableRepository.findById(id);
        if(found.isEmpty()){
            return Map.of("status", "Error", "message", "Table not found");
        }
        Map<String, Object> respone = new HashMap<>();

        respone.put("status", "Success");
        respone.put("data", found.get());

        return respone;
    }

    @PostMapping
    public Map<String, Object> create(@Valid @RequestBody Table table) {
        table.setTableId(null);
        return Map.of("message", "Table inserted successfully",
                      "data", tableRepository.save(table));
    }

    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Long id, @Valid @RequestBody Table table){
        if(!tableRepository.existsById(id)){
            return Map.of("message", "table not found");
        }
        table.setTableId(id);
        return Map.of("message", "update table successfully",
         "data", tableRepository.save(table));
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id){
        if(!tableRepository.existsById(id)){
            return Map.of("message", "Table not found");
        }
        tableRepository.deleteById(id);
        return Map.of("message", "Delete table successfully");
    }
}
