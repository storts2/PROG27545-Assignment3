package sheridan.stortim.librarydataserver.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class BookData {
    private List<Book> books;
}
