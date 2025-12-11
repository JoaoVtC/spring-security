package sptech.school.demo.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import sptech.school.demo.entity.Jogo;
import sptech.school.demo.repositories.JogoRepository;
import sptech.school.demo.services.JogoServices;

import java.util.List;
import java.util.Optional;

@RestController
public class JogoController {
    private final JogoServices services;

    public JogoController(JogoServices services) {
        this.services = services;
    }

    @GetMapping("/")
    public List<Jogo> listar(){
        return services.listar();
    }

    @GetMapping("/{id}")
    public Optional<Jogo> listarPorId(@PathVariable Integer id){
        return services.listarPorId(id);
    }

    @PostMapping("/criar")
    public Jogo criar(@RequestBody Jogo novoJogo) {
       return services.criar(novoJogo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> atualizar(@PathVariable Integer id, @RequestBody Jogo jogoAtualizado){
        return services.atualizar(id, jogoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable Integer id){
        return services.deletar(id);
    }


}
