package client.serviceclient;

import client.serviceclient.dto.HeroDTO;
import client.serviceclient.dto.HeroPageDTO;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class HeroServiceClient {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String GO_FIGHTERS_HOST = "http://localhost:8090";
    private final String GO_FIGHTERS_HEROES_URL = "/api/v1/heroes";

    public ResponseEntity<HeroDTO> getHero(String id) {
        UriComponentsBuilder uriBuilder = UriComponentsBuilder.
                fromUriString(GO_FIGHTERS_HOST)
                .path(GO_FIGHTERS_HEROES_URL).path("/")
                .path(id);

        return restTemplate.getForEntity(
                uriBuilder.toUriString(),
                HeroDTO.class
                );
    }

    public ResponseEntity<HeroDTO> createHero(HeroDTO heroDTO) {
        UriComponentsBuilder uriBuilder = UriComponentsBuilder.
                fromUriString(GO_FIGHTERS_HOST)
                .path(GO_FIGHTERS_HEROES_URL);

        return restTemplate.postForEntity(
                uriBuilder.toUriString(),
                heroDTO,
                HeroDTO.class
        );
    }

    public ResponseEntity<HeroPageDTO> getHeroes(int page, int size) {
        UriComponentsBuilder uriBuilder = UriComponentsBuilder.
                fromUriString(GO_FIGHTERS_HOST)
                .path(GO_FIGHTERS_HEROES_URL)
                .queryParam("page", page)
                .queryParam("size", size);

        return restTemplate.getForEntity(
                uriBuilder.toUriString(),
                HeroPageDTO.class
        );
    }

    public ResponseEntity<HeroDTO> updateHero(String id, HeroDTO heroDTO) {
        UriComponentsBuilder uriBuilder = UriComponentsBuilder.
                fromUriString(GO_FIGHTERS_HOST)
                .path(GO_FIGHTERS_HEROES_URL).path("/")
                .path(id);

        HttpEntity<HeroDTO> requestEntity = new HttpEntity<>(heroDTO);

        return restTemplate.exchange(
                uriBuilder.toUriString(),
                HttpMethod.PUT,
                requestEntity,
                HeroDTO.class
        );
    }

    public ResponseEntity<HeroDTO> deleteHero(String id) {
        UriComponentsBuilder uriBuilder = UriComponentsBuilder.
                fromUriString(GO_FIGHTERS_HOST)
                .path(GO_FIGHTERS_HEROES_URL).path("/")
                .path(id);

        return restTemplate.exchange(
                uriBuilder.toUriString(),
                HttpMethod.DELETE,
                null,
                HeroDTO.class
        );
    }

    public void deleteAllHeroes() {
        UriComponentsBuilder uriBuilder = UriComponentsBuilder.
                fromUriString(GO_FIGHTERS_HOST)
                .path(GO_FIGHTERS_HEROES_URL);

        restTemplate.exchange(
                uriBuilder.toUriString(),
                HttpMethod.DELETE,
                null,
                Void.class
        );
    }

    public HeroServiceClient() {
    }
}





