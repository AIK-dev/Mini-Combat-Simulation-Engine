package com.example.demo.service;

import academyocean.herocombatgame.spring.GoFightersSpringApplication;
import academyocean.herocombatgame.spring.dto.HeroDTO;
import academyocean.herocombatgame.spring.model.ClassType;
import academyocean.herocombatgame.spring.service.HeroService;
import academyocean.herocombatgame.spring.web.errors.HeroNotFoundException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

@SpringBootTest(classes = GoFightersSpringApplication.class)
public class HeroServiceIntegrationTest {
    @Autowired
    private HeroService heroService;

    @AfterEach
    public void afterEach() {
        heroService.deleteAllHeroes();
    }

    public HeroDTO generateSampleHero() {
        HeroDTO heroOneDTO = new HeroDTO();

        String testName = "Achilles";
        ClassType testClassType = ClassType.Knight;
        Double testAttackPoints = 400.25;
        Double testHealthPoints = 400.35;
        Double testDefensePoints = 400.45;

        heroOneDTO.setId("sample-id");
        heroOneDTO.setName(testName);
        heroOneDTO.setClassName(testClassType);
        heroOneDTO.setAttackPoints(testAttackPoints);
        heroOneDTO.setHealthPoints(testHealthPoints);
        heroOneDTO.setDefensePoints(testDefensePoints);

        HeroDTO createdHeroDTO = new HeroDTO();
        try {
            createdHeroDTO = heroService.createHero(heroOneDTO);
        } catch (Exception e) {
            Assertions.fail("Failed to create hero", e);
        }

        return createdHeroDTO;
    }

    @Test
    public void whenHeroIsCreated_ThenHeroHasAllCorrectProperties() {
        HeroDTO heroOneDTO = new HeroDTO();

        String testId = "my-sample-id";
        String testName = "Achilles";
        ClassType testClassType = ClassType.Knight;
        Double testAttackPoints = 400.25;
        Double testHealthPoints = 400.35;
        Double testDefensePoints = 400.45;

        heroOneDTO.setId(testId);
        heroOneDTO.setName(testName);
        heroOneDTO.setClassName(testClassType);
        heroOneDTO.setAttackPoints(testAttackPoints);
        heroOneDTO.setHealthPoints(testHealthPoints);
        heroOneDTO.setDefensePoints(testDefensePoints);

        HeroDTO createdHero = new HeroDTO();
        try {
            createdHero = heroService.createHero(heroOneDTO);
        } catch (Exception e) {
            Assertions.fail("Failed to create hero", e);
        }

        assertEquals(createdHero.getName(), testName);
        assertEquals(createdHero.getClassName(), testClassType);
        assertEquals(createdHero.getAttackPoints(), testAttackPoints);
        assertEquals(createdHero.getDefensePoints(), testDefensePoints);
        assertEquals(createdHero.getHealthPoints(), testHealthPoints);
    }

    @Test
    public void whenHeroIsUpdated_ThenHeroFieldsCorrectlyReflectChanges() {
        HeroDTO originalHero = generateSampleHero();

        String newName = "Achilles";
        ClassType newClassType = ClassType.Knight;
        Double newAttackPoints = 320.25;
        Double newHealthPoints = 300.35;
        Double newDefensePoints = 300.45;

        HeroDTO heroEditDTO = new HeroDTO();
        heroEditDTO.setName(newName);
        heroEditDTO.setClassName(newClassType);
        heroEditDTO.setAttackPoints(newAttackPoints);
        heroEditDTO.setHealthPoints(newHealthPoints);
        heroEditDTO.setDefensePoints(newDefensePoints);

        HeroDTO updatedHero = heroService.updateHero(originalHero.getId(), heroEditDTO);

        assertEquals(updatedHero.getName(), newName);
        assertEquals(updatedHero.getClassName(), newClassType);
        assertEquals(newAttackPoints, updatedHero.getAttackPoints());
        assertEquals(newDefensePoints, updatedHero.getDefensePoints());
        assertEquals(newHealthPoints, updatedHero.getHealthPoints());
    }

    @Test
    public void whenProvidedIncorrectId_ThenExceptionIsThrown() {
        String falseId = "my-false-hero-id";
        Exception exception = assertThrows( HeroNotFoundException.class,
                () -> heroService.getHeroDTOById(falseId));
    }

    @Test
    public void whenHeroesAreDeleted_ThenHeroesAreNoLongerRetrievable() {
        HeroDTO heroOne = new HeroDTO();
        heroOne.setName("Achilles");
        heroOne.setClassName(ClassType.Monk);

        HeroDTO heroTwo = new HeroDTO();
        heroTwo.setName("Perseus");
        heroTwo.setClassName(ClassType.Warrior);

        try {
            heroService.createHero(heroOne);
            heroService.createHero(heroTwo);
        } catch (Exception e) {
            Assertions.fail("Failed to create hero", e);
        }

        List<HeroDTO> heroList = heroService.getAllHeroes();
        assertThat(heroList).hasSize(2);
    }

    @Test
    public void whenGivenHeroId_SuccessfullyDeletesHero() {
        HeroDTO heroOne = generateSampleHero();

        HeroDTO heroDTO = new HeroDTO();
        try {
            heroDTO = heroService.createHero(heroOne);
        } catch (Exception e) {
            Assertions.fail("Failed to create hero", e);
        }

        heroService.deleteById(heroDTO.getId());

        List<HeroDTO> heroList = heroService.getAllHeroes();
        assertThat(heroList).hasSize(0);
    }

    @Test
    public void whenDeleteAllHeroes_ThenHeroesAreNoLongerRetrievable() {
        HeroDTO heroOne = new HeroDTO();
        heroOne.setName("Achilles");
        heroOne.setClassName(ClassType.Monk);

        HeroDTO heroTwo = new HeroDTO();
        heroTwo.setName("Perseus");
        heroTwo.setClassName(ClassType.Warrior);

        try {
            heroService.createHero(heroOne);
            heroService.createHero(heroTwo);
        } catch (Exception e) {
            Assertions.fail("Failed to create hero", e);
        }

        heroService.deleteAllHeroes();

        List<HeroDTO> heroList = heroService.getAllHeroes();

        assertThat(heroList).hasSize(0);
    }

}
