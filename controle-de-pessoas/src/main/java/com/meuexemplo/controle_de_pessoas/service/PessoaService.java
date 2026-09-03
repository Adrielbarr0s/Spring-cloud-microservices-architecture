package com.meuexemplo.controle_de_pessoas.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.meuexemplo.controle_de_pessoas.client.AnimaisFeignClient;
import com.meuexemplo.controle_de_pessoas.dto.AnimalResponseDTO;
import com.meuexemplo.controle_de_pessoas.model.Pessoa;
import com.meuexemplo.controle_de_pessoas.repository.PessoaRepository;

@Service
public class PessoaService {

    private static final Logger log = LoggerFactory.getLogger(PessoaService.class);

    private final PessoaRepository repository;
    private final AnimaisFeignClient animaisFeignClient;

    public PessoaService(PessoaRepository repository, AnimaisFeignClient animaisFeignClient) {
        this.repository = repository;
        this.animaisFeignClient = animaisFeignClient;
    }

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
                List<AnimalResponseDTO> animais = animaisFeignClient.obterAnimaisPorDono(id);
                pessoa.setAnimais(animais != null ? animais : List.of());
            } catch (Exception e) {
                log.warn("Falha ao comunicar com microsserviço de animais para o dono {}: {}", id, e.getMessage());
                pessoa.setAnimais(List.of());
            }
            return Optional.of(pessoa);
        }
        return Optional.empty();
    }
}
