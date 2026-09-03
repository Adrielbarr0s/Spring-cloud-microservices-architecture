package br.com.teste.animaisms.view.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.teste.animaisms.compartilhado.AnimalDto;
import br.com.teste.animaisms.service.AnimalService;
import br.com.teste.animaisms.view.model.AnimalModeloInclusao;
import br.com.teste.animaisms.view.model.AnimalModeloAlteracao;

@WebMvcTest(AnimalController.class)
class AnimalControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AnimalService service;

    @SpyBean
    private ModelMapper mapper;

    @Autowired
    private ObjectMapper objectMapper;

    private AnimalDto animalDto;

    @BeforeEach
    void setUp() {
        animalDto = new AnimalDto();
        animalDto.setId(1);
        animalDto.setNome("Rex");
        animalDto.setRaca("Poodle");
        animalDto.setIdade(3);
        animalDto.setDono(1);
    }

    @Test
    void testObterTodos() throws Exception {
        List<AnimalDto> lista = new ArrayList<>();
        lista.add(animalDto);

        when(service.obterTodos()).thenReturn(lista);

        mockMvc.perform(get("/api/animais"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Rex"));
    }

    @Test
    void testCriarAnimal() throws Exception {
        AnimalModeloInclusao inclusao = new AnimalModeloInclusao();
        inclusao.setNome("Rex");
        inclusao.setRaca("Poodle");
        inclusao.setIdade(3);
        inclusao.setDono(1);

        when(service.criarAnimal(any(AnimalDto.class))).thenReturn(animalDto);

        mockMvc.perform(post("/api/animais")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(inclusao)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Rex"));
    }

    @Test
    void testObterPorId() throws Exception {
        when(service.obterPorId(1)).thenReturn(Optional.of(animalDto));

        mockMvc.perform(get("/api/animais/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Rex"));
    }
    
    @Test
    void testAtualizarAnimal() throws Exception {
        AnimalModeloAlteracao alteracao = new AnimalModeloAlteracao();
        alteracao.setId(1);
        alteracao.setDono(1);
        alteracao.setNome("Rex Alterado");
        alteracao.setRaca("Poodle");
        alteracao.setIdade(4);

        AnimalDto dtoAlterado = new AnimalDto();
        dtoAlterado.setId(1);
        dtoAlterado.setNome("Rex Alterado");

        when(service.atualizarAnimal(eq(1), any(AnimalDto.class))).thenReturn(dtoAlterado);

        mockMvc.perform(put("/api/animais/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(alteracao)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Rex Alterado"));
    }
}
