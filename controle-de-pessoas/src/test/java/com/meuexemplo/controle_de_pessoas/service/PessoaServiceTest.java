package com.meuexemplo.controle_de_pessoas.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.meuexemplo.controle_de_pessoas.client.AnimaisFeignClient;
import com.meuexemplo.controle_de_pessoas.model.Pessoa;
import com.meuexemplo.controle_de_pessoas.repository.PessoaRepository;

@ExtendWith(MockitoExtension.class)
class PessoaServiceTest {

    @Mock
    private PessoaRepository repository;

    @Mock
    private AnimaisFeignClient animaisFeignClient;

    @InjectMocks
    private PessoaService service;

    private Pessoa pessoa;

    @BeforeEach
    void setUp() {
        pessoa = new Pessoa();
        pessoa.setId(1);
        pessoa.setNome("João da Silva");
    }

    @Test
    void testObterTodos() {
        List<Pessoa> lista = new ArrayList<>();
        lista.add(pessoa);

        when(repository.findAll()).thenReturn(lista);

        List<Pessoa> resultado = service.obterTodos();

        assertEquals(1, resultado.size());
        assertEquals("João da Silva", resultado.get(0).getNome());
    }

    @Test
    void testCriarPessoa() {
        when(repository.save(any(Pessoa.class))).thenReturn(pessoa);

        Pessoa salva = service.criarPessoa(pessoa);

        assertEquals("João da Silva", salva.getNome());
        assertEquals(1, salva.getId());
    }

    @Test
    void testObterPorId() {
        when(repository.findById(1)).thenReturn(Optional.of(pessoa));
        when(animaisFeignClient.obterAnimaisPorDono(1)).thenReturn(new ArrayList<>());

        Optional<Pessoa> resultado = service.obterPorId(1);

        assertTrue(resultado.isPresent());
        assertEquals("João da Silva", resultado.get().getNome());
    }
}
