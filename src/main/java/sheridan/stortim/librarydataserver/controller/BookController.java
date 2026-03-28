package sheridan.stortim.librarydataserver.controller;

import sheridan.stortim.librarydataserver.data.Book;
import sheridan.stortim.librarydataserver.data.BookRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping("/allBooks")
    public List<Book> getAllBooks () {
        return bookRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Book> getBookById (@PathVariable String id) {
        return bookRepository.findById(id);
    }
}
