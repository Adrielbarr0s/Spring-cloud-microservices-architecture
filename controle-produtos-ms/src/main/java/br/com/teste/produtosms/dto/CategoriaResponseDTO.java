package br.com.teste.produtosms.dto;

import br.com.teste.produtosms.model.Categoria;

public record CategoriaResponseDTO(
    Long id,
    String nome
) {
    public static CategoriaResponseDTO fromEntity(Categoria categoria) {
        return new CategoriaResponseDTO(categoria.getId(), categoria.getNome());
    }
}
