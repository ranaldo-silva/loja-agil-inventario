package br.com.lojaagil.inventario.controller;

import br.com.lojaagil.inventario.dto.ItemRequestDTO;
import br.com.lojaagil.inventario.dto.ItemResponseDTO;
import br.com.lojaagil.inventario.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/itens")
public class ItemController {

    @Autowired
    private ItemService itemService;

    /**
     * Endpoint 3: POST /itens
     * Cadastra um novo item.
     * Usa @Valid para as validações de nome, valor e categoriaId.
     */
    @PostMapping
    public ResponseEntity<ItemResponseDTO> criarItem(@RequestBody @Valid ItemRequestDTO requestDTO) {
        ItemResponseDTO responseDTO = itemService.criarItem(requestDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(responseDTO.getId())
                .toUri();

        return ResponseEntity.created(location).body(responseDTO);
    }

    /**
     * Endpoint 4: GET /itens
     * Lista itens com paginação, ordenação e filtros (CA-04).
     * Os filtros 'nome' e 'categoriaId' são opcionais.
     */
    @GetMapping
    public ResponseEntity<Page<ItemResponseDTO>> listarItens(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Long categoriaId,
            @PageableDefault(sort = "nome", direction = org.springframework.data.domain.Sort.Direction.ASC) Pageable pageable) {

        Page<ItemResponseDTO> pagina = itemService.listarItens(nome, categoriaId, pageable);
        return ResponseEntity.ok(pagina);
    }
}