package br.com.alura.Literalura.Repository;

import br.com.alura.Literalura.Model.Author;
import br.com.alura.Literalura.Model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByTitulo(String titulo);

    List<Book> findByAutorContainingIgnoreCase(String autor);

    List<Book> findByTemaContainingIgnoreCase(String tema);

    boolean existsByTituloAndAutor(String titulo, Author author);
}
