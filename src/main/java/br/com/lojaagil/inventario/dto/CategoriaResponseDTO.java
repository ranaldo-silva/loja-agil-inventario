package br.com.lojaagil.inventario.dto;

import br.com.lojaagil.inventario.entity.Categoria;

public class CategoriaResponseDTO {

    private Long id;
    private String nome;

    // Construtor que mapeia a Entidade para o DTO
    public CategoriaResponseDTO(Categoria categoria) {
        this.id = categoria.getId();
        this.nome = categoria.getNome();
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}