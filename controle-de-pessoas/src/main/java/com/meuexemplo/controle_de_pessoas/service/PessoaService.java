package com.meuexemplo.controle_de_pessoas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.meuexemplo.controle_de_pessoas.model.Pessoa;
import com.meuexemplo.controle_de_pessoas.repository.PessoaRepository;
import com.meuexemplo.controle_de_pessoas.client.AnimaisFeignClient;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository repository;

    @Autowired
    private AnimaisFeignClient animaisFeignClient;

    public List<Pessoa> obterTodos() {
        return repository.findAll();
    }

    public Pessoa criarPessoa(Pessoa pessoa) {
        return repository.save(pessoa);
    }

    public Optional<Pessoa> obterPorId(Integer id) {
        Optional<Pessoa> pessoaOpt = repository.findById(id);
        if (pessoaOpt.isPresent()) {
            Pessoa pessoa = pessoaOpt.get();
            try {
                List<Object> animais = animaisFeignClient.obterAnimais();
                pessoa.setAnimais(animais);
            } catch (Exception e) {
                // Tratamento de falha no feign client (Circuit Breaker poderia ser usado aqui)
            }
            return Optional.of(pessoa);
        }
        return Optional.empty();
    }
}
