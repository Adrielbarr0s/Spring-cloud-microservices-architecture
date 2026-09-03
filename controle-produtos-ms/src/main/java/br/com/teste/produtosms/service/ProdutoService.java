package br.com.teste.produtosms.service;

import br.com.teste.produtosms.dto.ProdutoRequestDTO;
import br.com.teste.produtosms.dto.ProdutoResponseDTO;
import br.com.teste.produtosms.model.Categoria;
import br.com.teste.produtosms.model.Produto;
import br.com.teste.produtosms.repository.CategoriaRepository;
import br.com.teste.produtosms.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProdutoService(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository) {
        this.produtoRepository = produtoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<ProdutoResponseDTO> obterTodos() {
        return produtoRepository.findAll()
                .stream()
                .map(ProdutoResponseDTO::fromEntity)
                .toList();
    }

    public Optional<ProdutoResponseDTO> obterPorId(Long id) {
        return produtoRepository.findById(id)
                .map(ProdutoResponseDTO::fromEntity);
    }

    public ProdutoResponseDTO cadastrar(ProdutoRequestDTO dto) {
        Produto produto = new Produto();
        preencherDados(produto, dto);
        Produto salvo = produtoRepository.save(produto);
        return ProdutoResponseDTO.fromEntity(salvo);
    }

    public Optional<ProdutoResponseDTO> atualizar(Long id, ProdutoRequestDTO dto) {
        return produtoRepository.findById(id).map(produto -> {
            preencherDados(produto, dto);
            Produto atualizado = produtoRepository.save(produto);
            return ProdutoResponseDTO.fromEntity(atualizado);
        });
    }

    public boolean deletar(Long id) {
        if (produtoRepository.existsById(id)) {
            produtoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private void preencherDados(Produto produto, ProdutoRequestDTO dto) {
        produto.setNome(dto.nome());
        produto.setObservacao(dto.observacao());
        produto.setValor(dto.valor());
        produto.setQuantidade(dto.quantidade());
        produto.setDesconto(dto.desconto());
        produto.setAcrescimo(dto.acrescimo());

        if (dto.categoriaId() != null) {
            Categoria categoria = categoriaRepository.findById(dto.categoriaId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Categoria com ID " + dto.categoriaId() + " não foi encontrada"
                    ));
            produto.setCategoria(categoria);
        } else {
            produto.setCategoria(null);
        }
    }
}
