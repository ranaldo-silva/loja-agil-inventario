package br.com.lojaagil.inventario.repository;

import br.com.lojaagil.inventario.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 * Justificativa:
 * Estendemos JpaSpecificationExecutor para permitir a criação de queries
 * dinâmicas (filtros) de forma segura e flexível, como solicitado no
 * Cenário de Aceite CA-04 (filtros por nome e categoria).
 */
public interface ItemRepository extends JpaRepository<Item, Long>, JpaSpecificationExecutor<Item> {
}