package academyocean.herocombatgame.spring.web.errors;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
@Setter
public class GoFightersApiError {

    private HttpStatusCode httpStatusCode;
    private String message;
    private List<String> errors;

    public GoFightersApiError(HttpStatusCode httpStatusCode, String message) {
        this.httpStatusCode = httpStatusCode;
        this.message = message;
        this.errors = new ArrayList<>();
    }

    public GoFightersApiError(HttpStatusCode httpStatusCode, String message, List<String> errors) {
        this.httpStatusCode = httpStatusCode;
        this.message = message;
        this.errors = errors;
    }
}