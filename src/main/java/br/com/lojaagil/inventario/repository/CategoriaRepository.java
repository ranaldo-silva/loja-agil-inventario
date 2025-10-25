package br.com.lojaagil.inventario.repository;

import br.com.lojaagil.inventario.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    /**
     * Método usado para verificar se já existe uma categoria com este nome.
     * Essencial para o Cenário de Aceite CA-02 (Categoria duplicada).
     */
    boolean existsByNome(String nome);
}