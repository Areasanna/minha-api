package com.example.minha_api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List; // Importação correta (java.util)

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final List<String> usuarios = new ArrayList<>(
            List.of("Ana", "Bruno", "Carla")
    );
    // GET /usuarios → Retorna a lista completa
    @GetMapping
    public List<String> listar() {
        return usuarios;
    }

    // GET /usuarios/{id} → Busca por índice
    @GetMapping("/{id}")
    public ResponseEntity<String> buscar(@PathVariable int id) {
        if (id < 0 || id >= usuarios.size()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuarios.get(id));
    }

    // POST /usuarios → Adiciona novo
    @PostMapping
    public ResponseEntity<String> criar(@RequestBody String nome) {
        usuarios.add(nome);
        return ResponseEntity.status(HttpStatus.CREATED).body(nome);
    }

    // DELETE /usuarios/{id} → Remove
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable int id) {
        if (id < 0 || id > usuarios.size()) {
            return ResponseEntity.notFound().build();
        }
        usuarios.remove(id);
        return ResponseEntity.noContent().build();
    }
}