package br.com.teste.produtosms.service;

import br.com.teste.produtosms.dto.ProdutoRequestDTO;
import br.com.teste.produtosms.dto.ProdutoResponseDTO;
import br.com.teste.produtosms.model.Categoria;
import br.com.teste.produtosms.model.Produto;
import br.com.teste.produtosms.repository.CategoriaRepository;
import br.com.teste.produtosms.repository.ProdutoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private ProdutoService service;

    private Produto produto;
    private Categoria categoria;

    @BeforeEach
    void setUp() {
        categoria = new Categoria(1L, "Alimentos");
        produto = new Produto();
        produto.setId(1L);
        produto.setNome("Ração Premium");
        produto.setValor(150.0);
        produto.setQuantidade(2);
        produto.setCategoria(categoria);
    }

    @Test
    void testObterTodos() {
        when(produtoRepository.findAll()).thenReturn(List.of(produto));

        List<ProdutoResponseDTO> resultado = service.obterTodos();

        assertEquals(1, resultado.size());
        assertEquals("Ração Premium", resultado.get(0).nome());
        assertEquals("Alimentos", resultado.get(0).categoriaNome());
    }

    @Test
    void testObterPorIdQuandoExiste() {
        when(produtoRepository.findById(1L)).thenReturn(Optional.of(produto));

        Optional<ProdutoResponseDTO> resultado = service.obterPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Ração Premium", resultado.get().nome());
    }

    @Test
    void testCadastrarComSucesso() {
        ProdutoRequestDTO dto = new ProdutoRequestDTO(
                "Ração Premium", "Observação", 150.0, 2, 0.0, 0.0, 1L
        );

        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoria));
        when(produtoRepository.save(any(Produto.class))).thenReturn(produto);

        ProdutoResponseDTO resultado = service.cadastrar(dto);

        assertNotNull(resultado);
        assertEquals("Ração Premium", resultado.nome());
        verify(produtoRepository).save(any(Produto.class));
    }

    @Test
    void testCadastrarComCategoriaInexistenteDeveLancarExcecao() {
        ProdutoRequestDTO dto = new ProdutoRequestDTO(
                "Ração Premium", "Observação", 150.0, 2, 0.0, 0.0, 99L
        );

        when(categoriaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () -> service.cadastrar(dto));
        verify(produtoRepository, never()).save(any(Produto.class));
    }

    @Test
    void testDeletarQuandoExiste() {
        when(produtoRepository.existsById(1L)).thenReturn(true);

        boolean resultado = service.deletar(1L);

        assertTrue(resultado);
        verify(produtoRepository).deleteById(1L);
    }

    @Test
    void testDeletarQuandoNaoExiste() {
        when(produtoRepository.existsById(2L)).thenReturn(false);

        boolean resultado = service.deletar(2L);

        assertFalse(resultado);
        verify(produtoRepository, never()).deleteById(2L);
    }
}
