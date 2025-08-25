package academyocean.herocombatgame.spring.dto;

import academyocean.herocombatgame.spring.model.ClassType;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import lombok.*;

@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class HeroDTO {

    private String id;
    private String name;

    private ClassType className;

    private Double attackPoints;
    private Double healthPoints;
    private Double defensePoints;
}
