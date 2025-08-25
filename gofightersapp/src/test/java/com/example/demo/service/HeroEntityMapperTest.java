package com.example.demo.service;

import academyocean.herocombatgame.spring.GoFightersSpringApplication;
import academyocean.herocombatgame.spring.dto.HeroDTO;
import academyocean.herocombatgame.spring.mappers.HeroEntityMapper;
import academyocean.herocombatgame.spring.model.ClassType;
import academyocean.herocombatgame.spring.model.Hero;
import academyocean.herocombatgame.spring.model.HeroCombatAttributes;
import academyocean.herocombatgame.spring.model.HeroStatistics;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = GoFightersSpringApplication.class)
public class HeroEntityMapperTest {

    @Autowired
    HeroEntityMapper heroEntityMapper;

    @Test
    public void whenGivenHeroDTO_ThenEntityIsCreated() {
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

        Hero convertedHero = heroEntityMapper.convertToEntity(heroOneDTO);

        assertEquals(convertedHero.getName(), testName);
        assertEquals(convertedHero.getClassName(), testClassType);
        assertEquals(convertedHero.getAttributes().getAttackPoints(), testAttackPoints);
        assertEquals(convertedHero.getAttributes().getDefensePoints(), testDefensePoints);
        assertEquals(convertedHero.getAttributes().getHealthPoints(), testHealthPoints);
    }

    @Test
    public void whenGivenHeroEntity_ThenCreatesHeroDTO() {
        Hero createdHero = new Hero();

        String testId = "my-sample-id";
        String testName = "Achilles";
        ClassType testClassType = ClassType.Knight;
        Double testAttackPoints = 400.25;
        Double testHealthPoints = 400.35;
        Double testDefensePoints = 400.45;

        createdHero.setId(testId);
        createdHero.setName(testName);
        createdHero.setClassName(testClassType);

        HeroCombatAttributes heroCombatAttributes = new HeroCombatAttributes(
                testHealthPoints,
                testAttackPoints,
                testDefensePoints
        );

        HeroStatistics heroStatistics = new HeroStatistics();

        createdHero.setAttributes(heroCombatAttributes);
        createdHero.setStatistics(heroStatistics);

        assertEquals(createdHero.getName(), testName);
        assertEquals(createdHero.getClassName(), testClassType);
        assertEquals(createdHero.getAttributes().getAttackPoints(), testAttackPoints);
        assertEquals(createdHero.getAttributes().getDefensePoints(), testDefensePoints);
        assertEquals(createdHero.getAttributes().getHealthPoints(), testHealthPoints);
    }

}
