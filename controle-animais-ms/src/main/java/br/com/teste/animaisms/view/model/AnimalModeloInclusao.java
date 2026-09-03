package br.com.teste.animaisms.view.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class AnimalModeloInclusao {

    @NotNull(message = "O ID do dono é obrigatório")
    private Integer dono;

    @NotBlank(message = "O nome do animal é obrigatório")
    @Size(min = 2, max = 100, message = "O nome deve ter entre 2 e 100 caracteres")
    private String nome;

    @NotNull(message = "A idade é obrigatória")
    @PositiveOrZero(message = "A idade não pode ser negativa")
    private Integer idade;

    @NotBlank(message = "A raça é obrigatória")
    @Size(min = 2, max = 50, message = "A raça deve ter entre 2 e 50 caracteres")
    private String raca;

    public Integer getDono() {
        return dono;
    }

    public void setDono(Integer dono) {
        this.dono = dono;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }
}