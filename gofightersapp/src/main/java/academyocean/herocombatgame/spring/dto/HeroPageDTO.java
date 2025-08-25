package academyocean.herocombatgame.spring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class HeroPageDTO {

    List<HeroDTO> content;

    int page;
    int size;
}
