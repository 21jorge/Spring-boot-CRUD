package inforcol.seguros.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import inforcol.seguros.model.BookModel;



public interface BookRepository extends JpaRepository<BookModel, Long> {
    Optional<BookModel> findByTitulo(String titulo);

}
