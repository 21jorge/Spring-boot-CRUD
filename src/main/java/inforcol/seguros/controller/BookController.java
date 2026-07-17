package inforcol.seguros.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import inforcol.seguros.model.BookModel;
import inforcol.seguros.service.BookService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/books")
@Slf4j 
public class BookController {
    
    @Autowired
    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<BookModel>> getBooks() {
        log.info("BookControler -> getBooks");
        return ResponseEntity.ok(bookService.listBooks());
   }

   @PostMapping("/create")
   public ResponseEntity<BookModel> create(@RequestBody BookModel book) {
        
        BookModel savedProduct = this.bookService.createbook(book);
        log.info("BookControler -> createBook");
        return ResponseEntity.ok(savedProduct);
   }

   @GetMapping("filter/{id}")
   public ResponseEntity<BookModel> obtenerPorId(@PathVariable Long id) {
        log.info("BookControler -> ObtenerPorId {}", bookService.getBookById(id));
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
   }

   @GetMapping("filter/tittle/{titulo}")
    public ResponseEntity<BookModel> obtenerPorTitulo(@PathVariable String titulo) {
        log.info("BookController -> obtenerPorTitulo {}", bookService.getBookByTitulo(titulo));
        return bookService.getBookByTitulo(titulo)
                .map(ResponseEntity::ok) 
                .orElse(ResponseEntity.notFound().build()); 
    } 

     
    @PutMapping("edit/{id}")
    public ResponseEntity<BookModel> actualizar(@PathVariable Long id, @RequestBody BookModel book) {
        BookModel updatedProduct = bookService.updateBook(id, book);
        log.info("BookController -> actualizar {}", bookService.updateBook(id, book));
        return ResponseEntity.ok(updatedProduct); 
    }

    
    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        bookService.deleteBook(id);
        log.info("BookController -> eliminar");
        return ResponseEntity.noContent().build(); 
    }
}