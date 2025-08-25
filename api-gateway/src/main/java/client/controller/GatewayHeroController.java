package client.controller;

import client.service.GatewayHeroService;
import client.serviceclient.dto.HeroDTO;
import client.serviceclient.dto.HeroPageDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("gateway/v1/heroes")
public class GatewayHeroController {

    @Autowired
    private GatewayHeroService gatewayHeroService;

    @GetMapping
    public ResponseEntity<HeroPageDTO> getHeroes(@RequestParam(defaultValue = "0") Integer page, @RequestParam(defaultValue = "5") Integer size){
        HeroPageDTO heroPage = gatewayHeroService.getHeroes(page, size);
        return ResponseEntity.ok().body(heroPage);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HeroDTO> getHero(@PathVariable String id){
        HeroDTO foundHero = gatewayHeroService.getHero(id);
        return ResponseEntity.ok().body(foundHero);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HeroDTO> updateHero(@PathVariable("id") String id, @Valid @RequestBody HeroDTO heroDTO) {
        HeroDTO patchedHeroDTO = gatewayHeroService.updateHero(id, heroDTO);
        return ResponseEntity.ok(patchedHeroDTO);
    }

    @PostMapping
    public ResponseEntity<HeroDTO> createHero(@Valid @RequestBody HeroDTO requestHeroDTO){
        HeroDTO foundHero = gatewayHeroService.createHero(requestHeroDTO);
        return ResponseEntity.ok().body(foundHero);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HeroDTO> deleteHero(@PathVariable("id") String id){
        HeroDTO deletedHero = gatewayHeroService.deleteHero(id);
        return ResponseEntity.ok().body(deletedHero);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllHeroes() {
        gatewayHeroService.deleteAllHeroes();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).
                build();
    }
}