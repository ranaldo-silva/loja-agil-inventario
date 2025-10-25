package br.com.lojaagil.inventario.dto;

import jakarta.validation.constraints.NotBlank;

public class CategoriaRequestDTO {

    /**
     * Justificativa da Validação:
     * - @NotBlank: Garante a regra "Nomes... não podem ser aceitos em branco",
     * validando antes mesmo de chegar ao serviço ou banco.
     */
    @NotBlank(message = "O nome da categoria não pode estar em branco")
    private String nome;

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}