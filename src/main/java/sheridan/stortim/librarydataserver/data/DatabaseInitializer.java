package sheridan.stortim.librarydataserver.data;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;

@Component
@Slf4j
public class DatabaseInitializer {

    @Value("classpath:data/library.json")
    private Resource resourceFile;

    private final ObjectMapper objectMapper;
    private final BookRepository bookRepository;

    public DatabaseInitializer(
            ObjectMapper objectMapper,
            BookRepository bookRepository
    ) {
        this.objectMapper = objectMapper;
        this.bookRepository = bookRepository;
    }

    @PostConstruct
    public void readJsonFileAndSaveToDatabase() throws IOException {
        BookData data = objectMapper.readValue(resourceFile.getInputStream(), BookData.class);
        List<Book> books = data.getBooks();
        bookRepository.saveAll(books);
    }

}
