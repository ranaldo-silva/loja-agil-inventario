package br.com.lojaagil.inventario.service;

import br.com.lojaagil.inventario.dto.ItemRequestDTO;
import br.com.lojaagil.inventario.dto.ItemResponseDTO;
import br.com.lojaagil.inventario.entity.Categoria;
import br.com.lojaagil.inventario.entity.Item;
import br.com.lojaagil.inventario.exception.CategoriaNaoEncontradaException;
import br.com.lojaagil.inventario.repository.CategoriaRepository;
import br.com.lojaagil.inventario.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Transactional
    public ItemResponseDTO criarItem(ItemRequestDTO requestDTO) {
        // Regra de Negócio: CA-03 - Verificar se categoria existe
        Categoria categoria = categoriaRepository.findById(requestDTO.getCategoriaId())
                .orElseThrow(() -> new CategoriaNaoEncontradaException("Categoria com ID " + requestDTO.getCategoriaId() + " não encontrada."));

        Item novoItem = new Item();
        novoItem.setNome(requestDTO.getNome());
        novoItem.setValor(requestDTO.getValor());
        novoItem.setCategoria(categoria); // Associa o item à categoria encontrada

        Item itemSalvo = itemRepository.save(novoItem);

        return new ItemResponseDTO(itemSalvo);
    }

    @Transactional(readOnly = true)
    public Page<ItemResponseDTO> listarItens(String nome, Long categoriaId, Pageable pageable) {
        // Lógica de Filtro (CA-04) usando Specification

        // 1. Começa com uma especificação "vazia" (não filtra nada)
        Specification<Item> spec = Specification.where(null);

        // 2. Adiciona filtro de nome (parcial, case-insensitive) se fornecido
        if (nome != null && !nome.isBlank()) {
            spec = spec.and((root, query, criteriaBuilder) ->
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("nome")), "%" + nome.toLowerCase() + "%")
            );
        }

        // 3. Adiciona filtro de ID de categoria se fornecido
        if (categoriaId != null) {
            spec = spec.and((root, query, criteriaBuilder) ->
                    criteriaBuilder.equal(root.get("categoria").get("id"), categoriaId)
            );
        }

        // 4. Executa a busca com os filtros (spec) e a paginação (pageable)
        Page<Item> paginaDeItens = itemRepository.findAll(spec, pageable);

        // 5. Mapeia para DTO
        return paginaDeItens.map(ItemResponseDTO::new);
    }
}