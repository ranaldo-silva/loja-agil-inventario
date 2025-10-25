package br.com.lojaagil.inventario.dto;

import br.com.lojaagil.inventario.entity.Item;
import java.math.BigDecimal;

public class ItemResponseDTO {

    private Long id;
    private String nome;
    private BigDecimal valor;
    private Long categoriaId;
    private String categoriaNome; // Facilitador para o front-end

    // Construtor que mapeia a Entidade para o DTO
    public ItemResponseDTO(Item item) {
        this.id = item.getId();
        this.nome = item.getNome();
        this.valor = item.getValor();
        this.categoriaId = item.getCategoria().getId();
        this.categoriaNome = item.getCategoria().getNome();
    }

    // Getters
    public Long getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public BigDecimal getValor() {
        return valor;
    }
    public Long getCategoriaId() {
        return categoriaId;
    }
    public String getCategoriaNome() {
        return categoriaNome;
    }
}