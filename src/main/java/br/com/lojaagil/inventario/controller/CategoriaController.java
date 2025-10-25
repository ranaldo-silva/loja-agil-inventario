package br.com.lojaagil.inventario.controller;

import br.com.lojaagil.inventario.dto.CategoriaRequestDTO;
import br.com.lojaagil.inventario.dto.CategoriaResponseDTO;
import br.com.lojaagil.inventario.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    /**
     * Endpoint 1: POST /categorias
     * Cadastra uma nova categoria.
     * Usa @Valid para ativar as validações do DTO.
     */
    @PostMapping
    public ResponseEntity<CategoriaResponseDTO> criarCategoria(@RequestBody @Valid CategoriaRequestDTO requestDTO) {
        CategoriaResponseDTO responseDTO = categoriaService.criarCategoria(requestDTO);

        // Retorna 201 Created com a localização do novo recurso
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(responseDTO.getId())
                .toUri();

        return ResponseEntity.created(location).body(responseDTO);
    }

    /**
     * Endpoint 2: GET /categorias
     * Lista categorias com paginação e ordenação.
     * @PageableDefault: Define "nome,asc" como ordenação padrão se o front-end não enviar.
     */
    @GetMapping
    public ResponseEntity<Page<CategoriaResponseDTO>> listarCategorias(
            @PageableDefault(sort = "nome", direction = org.springframework.data.domain.Sort.Direction.ASC) Pageable pageable) {

        Page<CategoriaResponseDTO> pagina = categoriaService.listarCategorias(pageable);
        return ResponseEntity.ok(pagina);
    }
}