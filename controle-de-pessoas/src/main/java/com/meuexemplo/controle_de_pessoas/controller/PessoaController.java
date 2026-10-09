package com.meuexemplo.controle_de_pessoas.controller;

import java.util.List;
import java.util.Optional;

import com.meuexemplo.controle_de_pessoas.model.MensagemEmail;
import com.meuexemplo.controle_de_pessoas.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.meuexemplo.controle_de_pessoas.model.Pessoa;
import com.meuexemplo.controle_de_pessoas.service.PessoaService;

@RestController
@RequestMapping("/api/pessoas")
public class PessoaController {

    @Autowired
    private EmailService emailService;
    private final PessoaService service;

    public PessoaController(PessoaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Pessoa>> obterTodos() {
        return ResponseEntity.ok(service.obterTodos());
    }

    @PostMapping
    public ResponseEntity<Pessoa> criarPessoa(@RequestBody Pessoa pessoa) {
        Pessoa criada = service.criarPessoa(pessoa);
        return new ResponseEntity<>(criada, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pessoa> obterPorId(@PathVariable Integer id) {
        Optional<Pessoa> pessoa = service.obterPorId(id);
        return pessoa.map(ResponseEntity::ok)
                     .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PostMapping("/email")
    public ResponseEntity<String> enviarEmail(@RequestBody MensagemEmail email) {
        try {
            emailService.enviar(email);
            return ResponseEntity.ok("Deu certo");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao enviar e-mail: " + e.getMessage());
        }
    }
}