package br.com.lojaagil.inventario.service;

import br.com.lojaagil.inventario.dto.CategoriaRequestDTO;
import br.com.lojaagil.inventario.dto.CategoriaResponseDTO;
import br.com.lojaagil.inventario.entity.Categoria;
import br.com.lojaagil.inventario.exception.CategoriaDuplicadaException;
import br.com.lojaagil.inventario.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Transactional
    public CategoriaResponseDTO criarCategoria(CategoriaRequestDTO requestDTO) {
        // Regra de Negócio: CA-02 - Evitar duplicadas
        if (categoriaRepository.existsByNome(requestDTO.getNome())) {
            throw new CategoriaDuplicadaException("Categoria com o nome '" + requestDTO.getNome() + "' já existe.");
        }

        Categoria novaCategoria = new Categoria();
        novaCategoria.setNome(requestDTO.getNome());

        Categoria categoriaSalva = categoriaRepository.save(novaCategoria);

        return new CategoriaResponseDTO(categoriaSalva);
    }

    @Transactional(readOnly = true)
    public Page<CategoriaResponseDTO> listarCategorias(Pageable pageable) {
        // O JpaRepository já suporta Pageable automaticamente
        Page<Categoria> paginaDeCategorias = categoriaRepository.findAll(pageable);

        // Converte a Page<Categoria> para Page<CategoriaResponseDTO>
        return paginaDeCategorias.map(CategoriaResponseDTO::new);
    }
}