package br.com.lojaagil.inventario.entity;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Justificativa da Modelagem (nome):
     * - nullable=false: Garante a regra de negócio "Nomes... não podem ser aceitos em branco"
     * em nível de banco de dados.
     * - unique=true: Garante a regra "Categorias não devem se repetir" (CA-02).
     * O banco impedirá a inserção de nomes duplicados.
     */
    @Column(nullable = false, unique = true)
    private String nome;

    // Construtores
    public Categoria() {
    }

    public Categoria(String nome) {
        this.nome = nome;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // Equals e hashCode (Importante para JPA)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Categoria categoria = (Categoria) o;
        return Objects.equals(id, categoria.id) && Objects.equals(nome, categoria.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome);
    }
}