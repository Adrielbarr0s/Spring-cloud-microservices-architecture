package br.com.teste.produtosms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record ProdutoRequestDTO(
    @NotBlank(message = "O nome do produto é obrigatório")
    @Size(min = 2, max = 150, message = "O nome deve ter entre 2 e 150 caracteres")
    String nome,

    String observacao,

    @NotNull(message = "O valor é obrigatório")
    @PositiveOrZero(message = "O valor deve ser maior ou igual a zero")
    Double valor,

    @PositiveOrZero(message = "A quantidade deve ser maior ou igual a zero")
    Integer quantidade,

    @PositiveOrZero(message = "O desconto deve ser maior ou igual a zero")
    Double desconto,

    @PositiveOrZero(message = "O acréscimo deve ser maior ou igual a zero")
    Double acrescimo,

    Long categoriaId
) {}
