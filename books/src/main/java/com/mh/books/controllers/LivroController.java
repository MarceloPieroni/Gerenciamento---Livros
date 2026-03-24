package com.mh.books.controllers;

import com.mh.books.models.LivroModel;
import com.mh.books.services.LivroService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.swing.*;
import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController

@RequestMapping("/livros")

public class LivroController {
    @Autowired
    private LivroService livroService;

    @GetMapping
    public ResponseEntity<List<LivroModel>> procurarTodos(){
        List<LivroModel> request = livroService.listarTodos();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<LivroModel>> buscarPorId(@PathVariable Long id){
        Optional<LivroModel> request = livroService.buscaPorId(id);
        return  ResponseEntity.ok().body(request);
    }

    @PostMapping
    public ResponseEntity<LivroModel> inserirLivro(@RequestBody LivroModel livroModel){
        LivroModel request = livroService.inserirLivro(livroModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(request.getId()).toUri();

        return ResponseEntity.created(uri).body(request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarLivro(@PathVariable Long id){
        livroService.deletarLivro(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivroModel> atualizarLivro(@PathVariable Long id, @RequestBody LivroModel livroModel){
        LivroModel request = livroService.atualizarLivro(id, livroModel);
        return ResponseEntity.status(201).body(request);
    }

}
