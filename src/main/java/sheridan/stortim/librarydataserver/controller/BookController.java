package sheridan.stortim.librarydataserver.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import sheridan.stortim.librarydataserver.data.Book;
import sheridan.stortim.librarydataserver.data.BookRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Operation(summary = "Returns all books")
    @GetMapping("/allBooks")
    public List<Book> getAllBooks () {
        return bookRepository.findAll();
    }

    @Operation(summary = "Returns a single book given an Id")
    @GetMapping("/{id}")
    public Optional<Book> getBookById (
            @Parameter(description = "Book Id")
            @PathVariable String id
    ) {
        if (bookRepository.findById(id).isEmpty()) {
            throw new NoSuchElementException("Book not found");
        }
        else {
            return bookRepository.findById(id);
        }
    }
}
