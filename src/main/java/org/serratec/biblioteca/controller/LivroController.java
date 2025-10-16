package org.serratec.biblioteca.controller;

import java.util.List;

import org.serratec.biblioteca.domain.Livro;
import org.serratec.biblioteca.exception.LivroNotFoundException;
import org.serratec.biblioteca.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroRepository livroRepository;

    @GetMapping
    public List<Livro> listar() {
        return livroRepository.findAll();
    }

    @GetMapping("/{id}")
    public Livro buscar(@PathVariable Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new LivroNotFoundException("Livro não encontrado"));
    }

    @PostMapping("/varios")
    public List<Livro> criarVarios(@RequestBody List<Livro> livros) {
        return livroRepository.saveAll(livros);
    }
    
    @PostMapping
    public Livro criar(@RequestBody Livro livro) {
        return livroRepository.save(livro);
    }
    
    @PutMapping("/{id}")
    public Livro atualizar(@PathVariable Long id, @RequestBody Livro livroAtualizado) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new LivroNotFoundException("Livro não encontrado"));
        
        livro.setTitulo(livroAtualizado.getTitulo());
        livro.setQtdPaginas(livroAtualizado.getQtdPaginas());
        livro.setPublicacao(livroAtualizado.getPublicacao());
        
        return livroRepository.save(livro);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new LivroNotFoundException("Livro não encontrado"));
        livroRepository.delete(livro);
    }
}
