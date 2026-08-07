package com.meuexemplo.controle_de_pessoas.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;

import com.meuexemplo.controle_de_pessoas.model.Pessoa;
import com.meuexemplo.controle_de_pessoas.client.AnimaisFeignClient;

@RestController
@RequestMapping("/api/pessoas")
public class PessoaController {

    @Autowired
    private AnimaisFeignClient animaisFeignClient;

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

    @PostMapping
    public ResponseEntity<Pessoa> criarPessoa(@RequestBody Pessoa pessoa) {
        // Here we just return the person for now as we don't have a service/repository yet,
        // or if they have a repository, we can save it.
        // For now, since they just want the 405 fixed, I'll return the object.
        return new ResponseEntity<>(pessoa, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pessoa> obterPorId(@PathVariable String id) {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Adriel");
        pessoa.setCpf("12345678900");
        
        // Chamada síncrona via Feign Client ao microsserviço controle-animais-ms
        List<Object> animais = animaisFeignClient.obterAnimais();
        pessoa.setAnimais(animais);

        return ResponseEntity.ok(pessoa);
    }
}