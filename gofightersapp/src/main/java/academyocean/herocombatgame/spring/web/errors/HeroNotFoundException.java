package academyocean.herocombatgame.spring.web.errors;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

public class HeroNotFoundException extends RuntimeException {
    private String heroId;

    public static HeroNotFoundException createWith(String heroId) {
        return new HeroNotFoundException(heroId);
    }

    public HeroNotFoundException(String heroId) {
        this.heroId = heroId;
    }

    public HttpStatusCode getStatusCode() {
        return HttpStatus.NOT_FOUND;
    }

    @Override
    public String getMessage() {
        return "Hero with id " + heroId + " could not be retrieved from database.";
    }
}
