package com.example.demo.controller;

import academyocean.herocombatgame.spring.GoFightersSpringApplication;
import academyocean.herocombatgame.spring.controller.HeroController;
import academyocean.herocombatgame.spring.dto.HeroDTO;
import academyocean.herocombatgame.spring.dto.HeroPageDTO;
import academyocean.herocombatgame.spring.mappers.HeroEntityMapper;
import academyocean.herocombatgame.spring.model.Hero;
import academyocean.herocombatgame.spring.model.HeroCombatAttributes;
import academyocean.herocombatgame.spring.service.HeroService;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.internal.verification.VerificationModeFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.assertj.core.api.Assertions.assertThat;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@WebMvcTest(HeroController.class)
@ContextConfiguration(classes = { GoFightersSpringApplication.class, HeroEntityMapper.class })
public class HeroControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private HeroService heroService;

    @Autowired
    private HeroEntityMapper heroEntityMapper;

    private List<HeroDTO> getAllHeroes() {
        List<HeroDTO> dtoList = new ArrayList<>();

        IntStream.range(0, 19).forEach(i -> {
            Hero hero = new Hero();
            hero.setName("Generated-Name" + i);
            hero.setAttributes(new HeroCombatAttributes());
            dtoList.add(heroEntityMapper.convertToDTO(hero));
        });

        return dtoList;
    }

    @Test
    void givenTotalHeroes19_thenResponseIsReturnedWithTheDesiredPageAndSize() throws Exception {
        List<HeroDTO> allHeroes = getAllHeroes();
        HeroPageDTO heroPageDTO = new HeroPageDTO(allHeroes, 1, 4);

        when(heroService.getHeroes(1, 5)).thenReturn(heroPageDTO);

        MvcResult result = mockMvc.perform(get("/api/v1/heroes?page=1&size=5"))
                .andExpect(status().isOk())
                .andReturn();

        MockHttpServletResponse response = result.getResponse();

        JSONObject jsonObject = new JSONObject(response.getContentAsString());
        assertThat(jsonObject.get("page")).isEqualTo(1);
        assertThat(jsonObject.get("size")).isEqualTo(4);
        assertThat(jsonObject.get("content")).isNotNull();
    }

    @Test
    public void whenPostEmployee_SavesSingleEmployee() throws Exception {
        HeroDTO hero = new HeroDTO();
        hero.setId("sample-id");
        hero.setName("Test-Hero");

        given(heroService.createHero(Mockito.any())).willReturn(hero);

        HeroDTO created = heroService.createHero(hero);

        assertThat(created).extracting(HeroDTO::getName).isEqualTo("Test-Hero");

        verify(heroService, VerificationModeFactory.times(1)).createHero(Mockito.any());
        reset(heroService);
    }

}
