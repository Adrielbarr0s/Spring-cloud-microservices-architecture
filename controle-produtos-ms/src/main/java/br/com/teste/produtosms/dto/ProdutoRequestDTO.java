package br.com.teste.produtosms.dto;

public record ProdutoRequestDTO(
    String nome,
    String observacao,
    Double valor,
    Integer quantidade,
    Double desconto,
    Double acrescimo,
    Long categoriaId
) {}
