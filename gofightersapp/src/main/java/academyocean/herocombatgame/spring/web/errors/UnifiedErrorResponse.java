package academyocean.herocombatgame.spring.web.errors;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

@Getter
@Setter
public class UnifiedErrorResponse extends ResponseEntity<Object> {

    private HttpStatusCode httpStatusCode;
    private String errorMessage;

    public UnifiedErrorResponse (GoFightersApiError apiError, HttpStatusCode httpStatusCode) {
        super(apiError, httpStatusCode);
    }
    public UnifiedErrorResponse(HttpStatusCode httpStatusCode, String errorMessage) {
        super(httpStatusCode);
        this.httpStatusCode = httpStatusCode;
        this.errorMessage = errorMessage;
    }
}
