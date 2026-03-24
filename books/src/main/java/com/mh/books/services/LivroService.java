package com.mh.books.services;

import com.mh.books.models.LivroModel;
import com.mh.books.repositories.LivroRepository;
import org.hibernate.sql.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class LivroService {
    @Autowired
    private LivroRepository livroRepository;

    public List<LivroModel> listarTodos(){
        return livroRepository.findAll();
    }

    public Optional<LivroModel> buscaPorId(Long id){
        return livroRepository.findById(id);
    }

    public LivroModel inserirLivro(LivroModel livroModel){
        return livroRepository.save(livroModel);
    }

    public void deletarLivro(Long id){
        livroRepository.deleteById(id);
    }

    public LivroModel atualizarLivro(Long id, LivroModel livroModel){
        LivroModel livro = livroRepository.findById(id).get();
        livro.setTitulo(livroModel.getTitulo());
        return livroRepository.save(livro);
    }


}
