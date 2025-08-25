package academyocean.herocombatgame.spring.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UuidGenerator;

@Getter
@Setter
@Entity
public class HeroStatistics {
    @Id
    @UuidGenerator
    private String id;

    protected Double totalDamage = 0.d;
    protected Integer successfulDodges = 0;
    protected Integer tournamentBattles = 0;
    protected Integer tournamentTurns = 0;


    @Getter
    protected Integer tournamentVictories = 0;

    public HeroStatistics() {
    }

    @OneToOne(mappedBy = "statistics")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Hero hero;

    public void addToDamageOutput(Double dealtDamage) {
        totalDamage = totalDamage + dealtDamage;
    }

    public void incrementNumberOfBattles() {
        tournamentBattles = tournamentBattles + 1;
    }

    public void addToTotalNumberOfTurns(Integer numberOfTurns) {
        tournamentTurns = tournamentTurns + numberOfTurns;
    }

    public void incrementNumberOfSuccessfulDodges() {
        int currentNumberOfDodges = getSuccessfulDodges();
        setSuccessfulDodges(currentNumberOfDodges + 1);
    }

    public void incrementNumberOfTournamentVictories() {
        int currentNumberOfTournamentVictories = getTournamentVictories();
        setTournamentVictories(currentNumberOfTournamentVictories + 1);
    }

}
