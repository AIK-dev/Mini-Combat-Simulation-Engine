package academyocean.herocombatgame.spring.mappers;

import academyocean.herocombatgame.spring.dto.HeroDTO;
import academyocean.herocombatgame.spring.model.Hero;
import academyocean.herocombatgame.spring.model.HeroCombatAttributes;
import academyocean.herocombatgame.spring.model.HeroStatistics;
import org.springframework.stereotype.Component;

@Component
public class HeroEntityMapper {
    public HeroDTO convertToDTO(Hero hero) {
        HeroDTO heroDTO = new HeroDTO();
        heroDTO.setId(hero.getId());
        heroDTO.setName(hero.getName());
        heroDTO.setClassName(hero.getClassName());
        heroDTO.setAttackPoints(hero.getAttributes().getAttackPoints());
        heroDTO.setDefensePoints(hero.getAttributes().getDefensePoints());
        heroDTO.setHealthPoints(hero.getAttributes().getHealthPoints());
        return heroDTO;
    }

    public Hero convertToEntity(HeroDTO heroBaseDTO) {
        Hero hero = new Hero();

        HeroCombatAttributes heroCombatAttributes = new HeroCombatAttributes(
                heroBaseDTO.getHealthPoints(),
                heroBaseDTO.getAttackPoints(),
                heroBaseDTO.getDefensePoints()
        );
        HeroStatistics heroStatistics = new HeroStatistics();
        hero.setAttributes(heroCombatAttributes);
        hero.setClassName(heroBaseDTO.getClassName());

        hero.setId(heroBaseDTO.getId());
        hero.setName(heroBaseDTO.getName());
        hero.setClassName(heroBaseDTO.getClassName());

        hero.setStatistics(heroStatistics);

        return hero;
    }

}
