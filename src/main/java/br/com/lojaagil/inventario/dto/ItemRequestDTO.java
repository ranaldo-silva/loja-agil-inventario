package br.com.lojaagil.inventario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public class ItemRequestDTO {

    @NotBlank(message = "O nome do item não pode estar em branco")
    private String nome;

    /**
     * Justificativa da Validação:
     * - @NotNull: Garante que o valor foi enviado.
     * - @PositiveOrZero: Garante a regra "Valores monetários devem ser maiores ou iguais a zero".
     */
    @NotNull(message = "O valor não pode ser nulo")
    @PositiveOrZero(message = "O valor deve ser maior ou igual a zero")
    private BigDecimal valor;

    /**
     * Justificativa da Modelagem:
     * - Recebemos apenas o ID da categoria, conforme padrão de APIs REST.
     * - @NotNull: Garante a regra "Itens sempre precisam estar associados a uma categoria".
     */
    @NotNull(message = "O ID da categoria é obrigatório")
    private Long categoriaId;

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(Long categoriaId) {
        this.categoriaId = categoriaId;
    }
}