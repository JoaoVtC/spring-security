package sptech.school.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sptech.school.demo.entity.Jogo;

public interface JogoRepository extends JpaRepository<Jogo, Integer> {

}
