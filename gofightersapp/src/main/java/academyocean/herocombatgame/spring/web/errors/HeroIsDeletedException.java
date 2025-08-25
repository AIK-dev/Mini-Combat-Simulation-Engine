package academyocean.herocombatgame.spring.web.errors;

public class HeroIsDeletedException extends RuntimeException {

    private String heroId;

    public HeroIsDeletedException createWith(String heroId) {
        return new HeroIsDeletedException(heroId);
    }

    public HeroIsDeletedException(String heroId) {
        this.heroId = heroId;
    }

    @Override
    public String getMessage() {
        return "Hero with id " + heroId + " has previously been deleted from database.";
    }
}
