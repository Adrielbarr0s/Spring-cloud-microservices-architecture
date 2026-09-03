package br.com.teste.produtosms.dto;

import br.com.teste.produtosms.model.Produto;
import java.time.LocalDateTime;

public record ProdutoResponseDTO(
    Long id,
    String nome,
    String observacao,
    LocalDateTime dataCadastro,
    Double valor,
    Integer quantidade,
    Double desconto,
    Double acrescimo,
    Double valorTotalCalculado,
    String categoriaNome
) {
    public static ProdutoResponseDTO fromEntity(Produto p) {
        return new ProdutoResponseDTO(
            p.getId(),
            p.getNome(),
            p.getObservacao(),
            p.getDataCadastro(),
            p.getValor(),
            p.getQuantidade(),
            p.getDesconto(),
            p.getAcrescimo(),
            p.getValorTotalCalculado(),
            p.getCategoria() != null ? p.getCategoria().getNome() : null
        );
    }
}
