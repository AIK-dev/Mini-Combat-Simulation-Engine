package client.service;

import client.serviceclient.HeroServiceClient;
import client.serviceclient.dto.HeroDTO;
import client.serviceclient.dto.HeroPageDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GatewayHeroService {

    @Autowired
    private HeroServiceClient heroServiceClient;
    public HeroDTO getHero(String id) {
        return heroServiceClient.getHero(id).getBody();
    }

    public HeroPageDTO getHeroes(int page, int size) {
        return heroServiceClient.getHeroes(page, size).getBody();
    }

    public HeroDTO createHero(HeroDTO heroDTO) {
        return heroServiceClient.createHero(heroDTO).getBody();
    }

    public HeroDTO updateHero(String id, HeroDTO heroDTO) {
        return heroServiceClient.updateHero(id, heroDTO).getBody();
    }

    public HeroDTO deleteHero(String id) {
        return heroServiceClient.deleteHero(id).getBody();
    }

    public void deleteAllHeroes() {
        heroServiceClient.deleteAllHeroes();
    }
}

