package br.com.teste.produtosms.controller;

import br.com.teste.produtosms.dto.ProdutoRequestDTO;
import br.com.teste.produtosms.dto.ProdutoResponseDTO;
import br.com.teste.produtosms.service.ProdutoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProdutoController.class)
class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProdutoService service;

    @Autowired
    private ObjectMapper objectMapper;

    private ProdutoResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        responseDTO = new ProdutoResponseDTO(
                1L, "Ração Premium", "Obs", LocalDateTime.now(),
                150.0, 2, 0.0, 0.0, 300.0, "Alimentos"
        );
    }

    @Test
    void testObterTodos() throws Exception {
        when(service.obterTodos()).thenReturn(List.of(responseDTO));

        mockMvc.perform(get("/api/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Ração Premium"));
    }

    @Test
    void testObterPorId() throws Exception {
        when(service.obterPorId(1L)).thenReturn(Optional.of(responseDTO));

        mockMvc.perform(get("/api/produtos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Ração Premium"));
    }

    @Test
    void testCadastrarComSucesso() throws Exception {
        ProdutoRequestDTO request = new ProdutoRequestDTO(
                "Ração Premium", "Obs", 150.0, 2, 0.0, 0.0, 1L
        );

        when(service.cadastrar(any(ProdutoRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(post("/api/produtos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Ração Premium"));
    }

    @Test
    void testCadastrarComValidacaoInvalidaDeveRetornar400() throws Exception {
        ProdutoRequestDTO request = new ProdutoRequestDTO(
                "", "Obs", -10.0, -1, 0.0, 0.0, 1L
        );

        mockMvc.perform(post("/api/produtos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }
}
