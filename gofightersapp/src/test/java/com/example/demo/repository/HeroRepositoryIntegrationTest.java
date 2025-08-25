package com.example.demo.repository;

import academyocean.herocombatgame.spring.GoFightersSpringApplication;
import academyocean.herocombatgame.spring.model.ClassType;
import academyocean.herocombatgame.spring.model.Hero;
import academyocean.herocombatgame.spring.repository.HeroRepository;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = GoFightersSpringApplication.class)
public class HeroRepositoryIntegrationTest {

    @Autowired
    private HeroRepository heroRepository;

    @AfterEach
    public void afterEach() {
        heroRepository.deleteAll();
    }

    @Test
    public void givenExampleHeroes_CorrectlyFindsHeroByName() {
        Hero heroOne = new Hero();
        heroOne.setName("Hector");
        heroOne.setClassName(ClassType.Warrior);

        heroRepository.save(heroOne);

        List<Hero> foundHeroes = heroRepository.findHeroByName("Hector");
        assertThat(foundHeroes).hasSize(1);
    }

    @Test
    public void givenExampleHeroes_CorrectlyFindsMultipleHeroesByName() {
        Hero heroOne = new Hero();
        heroOne.setName("Hercules");
        heroOne.setClassName(ClassType.Monk);

        Hero heroTwo = new Hero();
        heroTwo.setName("Hercules");
        heroOne.setClassName(ClassType.Warrior);

        Hero heroThree = new Hero();
        heroThree.setName("Achilles");

        heroRepository.save(heroOne);
        heroRepository.save(heroTwo);
        heroRepository.save(heroThree);

        List<Hero> foundHeroes = heroRepository.findHeroByName("Hercules");

        assertThat(foundHeroes).hasSize(2);
    }

    @Test
    public void givenExampleHeroes_CorrectlyFindsHeroesByClass() {
        Hero heroOne = new Hero();
        heroOne.setName("Orpheus");
        heroOne.setClassName(ClassType.Warrior);

        Hero heroTwo = new Hero();
        heroTwo.setName("Odysseus");
        heroTwo.setClassName(ClassType.Warrior);


        Hero heroThree = new Hero();
        heroThree.setName("Perseus");
        heroThree.setClassName(ClassType.Knight);

        heroRepository.save(heroOne);
        heroRepository.save(heroTwo);
        heroRepository.save(heroThree);

        List<Hero> warriorList = heroRepository.findHeroesByClassName(ClassType.Warrior);
        List<Hero> knightList = heroRepository.findHeroesByClassName(ClassType.Knight);

        assertThat(warriorList).hasSize(2);
        assertThat(knightList).hasSize(1);
    }

    @Test
    public void givenExampleHeroes_CorrectlyUpdatesHeroesByClass() {
        Hero heroOne = new Hero();
        heroOne.setName("Orpheus");
        heroOne.setClassName(ClassType.Warrior);

        Hero heroTwo = new Hero();
        heroTwo.setName("Odysseus");
        heroTwo.setClassName(ClassType.Warrior);

        Hero heroThree = new Hero();
        heroThree.setName("Perseus");
        heroThree.setClassName(ClassType.Knight);

        heroRepository.save(heroOne);
        heroRepository.save(heroTwo);
        heroRepository.save(heroThree);

        List<Hero> warriorsList = heroRepository.findHeroesByClassName(ClassType.Warrior);

        warriorsList.forEach(hero -> heroRepository.updateByClassName(hero.getId(), ClassType.Monk));

        List<Hero> monkList = heroRepository.findHeroesByClassName(ClassType.Monk);

        assertThat(monkList).hasSize(2);
    }

    @Test
    public void givenExampleHeroes_CorrectlyUpdatesHeroNames() {
        Hero heroOne = new Hero();
        heroOne.setName("Orpheus");
        heroOne.setClassName(ClassType.Warrior);

        Hero heroTwo = new Hero();
        heroTwo.setName("Orpheus");
        heroTwo.setClassName(ClassType.Warrior);

        Hero heroThree = new Hero();
        heroThree.setName("Perseus");
        heroThree.setClassName(ClassType.Knight);

        heroRepository.save(heroOne);
        heroRepository.save(heroTwo);
        heroRepository.save(heroThree);

        List<Hero> orpheusList = heroRepository.findHeroByName("Orpheus");

        orpheusList.forEach(hero -> heroRepository.updateHeroName(hero.getId(), "Theseus"));

        List<Hero> theseusList = heroRepository.findHeroByName("Theseus");
        List<Hero> perseusList = heroRepository.findHeroByName("Perseus");

        assertThat(theseusList).hasSize(2);
        assertThat(perseusList).hasSize(1);
    }

    @Test
    public void givenExampleHeroes_CorrectlySetsDeletedStatus() {
        Hero heroOne = new Hero();
        heroOne.setName("Hector");
        heroOne.setClassName(ClassType.Knight);

        Hero heroTwo = new Hero();
        heroTwo.setName("Hector");
        heroTwo.setClassName(ClassType.Knight);

        heroRepository.save(heroOne);
        heroRepository.save(heroTwo);

        List<Hero> hectorList = heroRepository.findHeroByName("Hector");

        hectorList.forEach(hero -> heroRepository.setDeletedToggle(hero.getId(), true));

        List<Hero> hectorListDeleted = heroRepository.findHeroByName("Hector");

        for (Hero hero : hectorListDeleted) {
            assertThat(hero.isDeleted()).isEqualTo(true);
        }
    }

}
