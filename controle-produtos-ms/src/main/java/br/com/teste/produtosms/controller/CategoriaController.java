package br.com.teste.produtosms.controller;

import br.com.teste.produtosms.dto.CategoriaRequestDTO;
import br.com.teste.produtosms.dto.CategoriaResponseDTO;
import br.com.teste.produtosms.model.Categoria;
import br.com.teste.produtosms.repository.CategoriaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaRepository repository;

    public CategoriaController(CategoriaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponseDTO>> obterTodas() {
        List<CategoriaResponseDTO> list = repository.findAll()
                .stream()
                .map(CategoriaResponseDTO::fromEntity)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponseDTO> obterPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(cat -> ResponseEntity.ok(CategoriaResponseDTO.fromEntity(cat)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CategoriaResponseDTO> criar(@RequestBody @Valid CategoriaRequestDTO dto) {
        Categoria categoria = new Categoria(null, dto.nome());
        Categoria salva = repository.save(categoria);
        return ResponseEntity.status(HttpStatus.CREATED).body(CategoriaResponseDTO.fromEntity(salva));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria não encontrada");
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
