package com.example.demo.service;

import com.example.demo.model.evmModel;
import com.example.demo.repository.evmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class evmService {

    @Autowired
    evmRepository evmRepository;

    public evmModel criarPessoa(evmModel estudanteModel){
        return evmRepository.save(estudanteModel);}

    public List<evmModel> ListarTodasPessoas(){
        return evmRepository.findAll();}

    public void deletarPessoa(Long id){
        evmRepository.deleteById(id);
    }

}
