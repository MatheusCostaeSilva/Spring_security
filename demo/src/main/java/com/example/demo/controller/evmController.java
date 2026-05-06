package com.example.demo.controller;

import com.example.demo.model.evmModel;
import com.example.demo.service.evmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class evmController {

    @Autowired
    private evmService evmService;

    @PostMapping
    public evmModel criarPessoa(@RequestBody evmModel evmModel){
        return evmService.criarPessoa(evmModel);}
    @GetMapping
    public List<evmModel> ListarTodasPessoas(){
        return evmService.ListarTodasPessoas();}
    @DeleteMapping("/{id}")
    public void deletarPessoa(@PathVariable Long id){
        evmService.deletarPessoa(id);
    }
}
