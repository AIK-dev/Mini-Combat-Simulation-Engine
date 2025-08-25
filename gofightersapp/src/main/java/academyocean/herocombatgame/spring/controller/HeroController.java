package academyocean.herocombatgame.spring.controller;

import academyocean.herocombatgame.spring.dto.HeroDTO;
import academyocean.herocombatgame.spring.dto.HeroPageDTO;
import academyocean.herocombatgame.spring.service.HeroService;
import academyocean.herocombatgame.spring.web.HeaderUtil;
import jakarta.validation.Valid;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.text.ParseException;

@RestController
@RequestMapping("/api/v1/heroes")
public class HeroController {
    private final Logger log = LoggerFactory.getLogger(HeroController.class);

    public final String BASE_API_PATH = "/api/v1/heroes/";
    public final String ENTITY_NAME = "Hero";

    @Autowired
    private HeroService heroService;

    @GetMapping
    public ResponseEntity<HeroPageDTO> getHeroes(@RequestParam(defaultValue = "0") Integer page, @RequestParam(defaultValue = "5") Integer size) {
        HeroPageDTO heroPageDTO = heroService.getHeroes(page, size);
        return ResponseEntity.ok()
                .headers(HeaderUtil.createPaginationHeaders(page, size))
                .body(heroPageDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HeroDTO> getHero(@PathVariable String id){
        HeroDTO foundHero = heroService.getHeroDTOById(id);
        return ResponseEntity.ok().body(foundHero);
    }

    @GetMapping("/attributes/{heroId}")
    public ResponseEntity<HeroDTO> getHeroAttributes(@PathVariable String heroId){
        HeroDTO foundHero = heroService.getHeroDTOById(heroId);
        return ResponseEntity.ok().body(foundHero);
    }

    @PostMapping(consumes = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<HeroDTO> createHero(@Valid @RequestBody HeroDTO requestHeroDTO) throws ParseException, URISyntaxException, BadRequestException {
        HeroDTO createdHeroDTO = heroService.createHero(requestHeroDTO);

        return ResponseEntity.created(new URI(BASE_API_PATH + createdHeroDTO.getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, createdHeroDTO.getId()))
                .body(createdHeroDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HeroDTO> updateHero(@PathVariable("id") String id, @Valid @RequestBody HeroDTO heroDTO) {
        HeroDTO patchedHeroDTO = heroService.updateHero(id, heroDTO);
        return ResponseEntity.ok(patchedHeroDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHero(@PathVariable("id") String id) {
        log.debug("Go Fighters: REST request to delete Hero with Id: {}", id);
        heroService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).headers(HeaderUtil.createEntityDeletionAlert("Hero", id)).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllHeroes() {
        log.debug("Go Fighters: REST request to delete all Heroes within the Hero Repository");
        heroService.deleteAllHeroes();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).
                headers(HeaderUtil.createAllEntitiesDeletionAlert("Hero")).build();
    }
}