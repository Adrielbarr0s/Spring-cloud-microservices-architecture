package com.meuexemplo.controle_de_pessoas.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.meuexemplo.controle_de_pessoas.model.Pessoa;

@RestController
@RequestMapping("/api/pessoas")
public class PessoaController {

    @GetMapping
    public List<Pessoa> obterTodos() {

        Pessoa p1 = new Pessoa();
        p1.setNome("João");
        p1.setEmail("joao@gmail.com");
        p1.setTelefone("2199999999");

        Pessoa p2 = new Pessoa();

        // Fazendo igualzinho o professor:
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(p1);
        pessoas.add(p2);

        return pessoas;
    }
}