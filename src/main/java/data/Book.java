package data;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Book {
    @Id
    private String bookId;
    private String isbn;
    private String bookTitle;
    private int pageCount;
    private boolean availability;
    private double lateFeeUsd;
}
