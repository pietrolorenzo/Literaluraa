package br.com.alura.Literalura.Repository;

import br.com.alura.Literalura.Model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    Optional<Author> findByNome(String nome);
}
