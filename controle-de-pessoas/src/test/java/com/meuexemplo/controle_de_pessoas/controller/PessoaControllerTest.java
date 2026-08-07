package com.meuexemplo.controle_de_pessoas.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.meuexemplo.controle_de_pessoas.model.Pessoa;

class PessoaControllerTest {

    private final PessoaController controller = new PessoaController();

    @Test
    void obterTodosDeveRetornarListaComDuasPessoas() {
        List<Pessoa> resultado = controller.obterTodos();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("João", resultado.get(0).getNome());
        assertEquals("joao@gmail.com", resultado.get(0).getEmail());
        assertEquals("2199999999", resultado.get(0).getTelefone());
    }
}
