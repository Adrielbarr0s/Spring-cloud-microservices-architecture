package br.com.teste.produtosms.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nome;

    private String observacao;

    private LocalDateTime dataCadastro;

    private Double valor;

    private Integer quantidade;

    private Double desconto;

    private Double acrescimo;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @PrePersist
    public void prePersist() {
        if (this.dataCadastro == null) {
            this.dataCadastro = LocalDateTime.now();
        }
        if (this.desconto == null) this.desconto = 0.0;
        if (this.acrescimo == null) this.acrescimo = 0.0;
        if (this.quantidade == null) this.quantidade = 0;
        if (this.valor == null) this.valor = 0.0;
    }

    // Método obrigatório da tarefa
    @Transient
    public Double getValorTotalCalculado() {
        double v = (this.valor != null) ? this.valor : 0.0;
        int q = (this.quantidade != null) ? this.quantidade : 0;
        double desc = (this.desconto != null) ? this.desconto : 0.0;
        double acr = (this.acrescimo != null) ? this.acrescimo : 0.0;

        return (v * q) - desc + acr;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { this.dataCadastro = dataCadastro; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public Double getDesconto() { return desconto; }
    public void setDesconto(Double desconto) { this.desconto = desconto; }

    public Double getAcrescimo() { return acrescimo; }
    public void setAcrescimo(Double acrescimo) { this.acrescimo = acrescimo; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}
