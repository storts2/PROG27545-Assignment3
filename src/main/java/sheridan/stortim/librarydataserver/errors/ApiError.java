package sheridan.stortim.librarydataserver.errors;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
public class ApiError {

    private int status;
    private String error;
    private String message;

    public ApiError(int status, String error, String message) {
        this.status = status;
        this.error = error;
        this.message = message;
    }
}
