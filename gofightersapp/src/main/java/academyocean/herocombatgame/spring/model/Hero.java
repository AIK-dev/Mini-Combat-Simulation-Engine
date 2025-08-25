package academyocean.herocombatgame.spring.model;

import jakarta.persistence.*;
import jakarta.persistence.CascadeType;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.*;

@Getter
@Setter
@Entity
@SQLRestriction("deleted = false")
public class Hero {

    @Id
    @UuidGenerator
    private String id;

    protected String name;
    @Column(name = "class_name")
    @Enumerated(EnumType.STRING)
    private ClassType className;
    private boolean deleted;

    @OneToOne(cascade = CascadeType.ALL)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(referencedColumnName = "id", name = "attributes_id")
    private HeroCombatAttributes attributes;

    @OneToOne(cascade = CascadeType.ALL)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(referencedColumnName = "id", name = "statistics_id")
    private HeroStatistics statistics;

    public Hero() {

    }
}




