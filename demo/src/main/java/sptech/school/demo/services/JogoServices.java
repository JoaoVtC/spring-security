package sptech.school.demo.services;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import sptech.school.demo.entity.Jogo;
import sptech.school.demo.repositories.JogoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class JogoServices {
    private JogoRepository repository;

    public JogoServices(JogoRepository repository) {
        this.repository = repository;
    }

    public List<Jogo> listar(){
        return repository.findAll();
    }

    public Optional<Jogo> listarPorId(Integer id){
        return repository.findById(id);
    }

    public Jogo criar(Jogo novoJogo) {
        return repository.save(novoJogo);
    }

    public ResponseEntity<String> atualizar(Integer id, Jogo jogoAtualizado ){
        return repository.findById(id)
                .map(jogo -> {
                    jogo.setDtLancamento(jogoAtualizado.getDtLancamento());
                    jogo.setNome(jogoAtualizado.getNome());
                    jogo.setPublisher(jogoAtualizado.getPublisher());
                    jogo.setDeveloper(jogoAtualizado.getDeveloper());
                    jogo.setQtdVendas(jogoAtualizado.getQtdVendas());
                    jogo.setPreco(jogoAtualizado.getPreco());

                    repository.save(jogo);
                    return ResponseEntity.ok("Valores atualizados com sucesso");
                })
                .orElseGet(() -> ResponseEntity.status(404).body("Valor não encontrado"));
    }

    public ResponseEntity<String> deletar( @RequestParam Integer id){
       repository.deleteById(id);
       return ResponseEntity.ok("Deletado com sucesso");
    }

}
