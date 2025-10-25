package br.com.lojaagil.inventario.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "itens")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Justificativa da Modelagem (nome):
     * - nullable=false: Garante que todo item tenha um nome.
     */
    @Column(nullable = false)
    private String nome;

    /**
     * Justificativa da Modelagem (valor):
     * - Usamos BigDecimal para precisão monetária, evitando problemas de
     * arredondamento de float/double.
     * - nullable=false: Garante que todo item tenha um valor.
     * - A regra "maior ou igual a zero" será tratada na validação (DTO)
     * antes de chegar na entidade.
     */
    @Column(nullable = false)
    private BigDecimal valor;

    /**
     * Justificativa da Modelagem (categoria):
     * - @ManyToOne: Um item pertence a UMA categoria.
     * - optional=false: Indica ao JPA que esta relação é obrigatória.
     * - @JoinColumn(nullable=false): Garante em nível de banco que a
     * coluna 'categoria_id' não pode ser nula, cumprindo a regra
     * "Itens sempre precisam estar associados a uma categoria".
     */
    @ManyToOne(optional = false)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    // Construtores
    public Item() {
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

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    // Equals e hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return Objects.equals(id, item.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}