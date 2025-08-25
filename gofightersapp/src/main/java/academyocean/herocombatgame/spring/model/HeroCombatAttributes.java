package academyocean.herocombatgame.spring.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

@Entity
@Getter
@Setter
public class HeroCombatAttributes {

    @Id
    @UuidGenerator
    private String id;

    protected Double healthPoints;
    protected Double attackPoints;
    protected Double defensePoints;

    public HeroCombatAttributes(Double healthPointsAttribute, Double attackPointsAttribute, Double defencePointsAttribute) {
        this.healthPoints = healthPointsAttribute;
        this.attackPoints = attackPointsAttribute;
        this.defensePoints = defencePointsAttribute;
    }

    public HeroCombatAttributes() {

    }
}
