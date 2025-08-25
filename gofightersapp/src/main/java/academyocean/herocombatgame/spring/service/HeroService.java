package academyocean.herocombatgame.spring.service;

import academyocean.herocombatgame.spring.dto.HeroDTO;
import academyocean.herocombatgame.spring.dto.HeroPageDTO;
import academyocean.herocombatgame.spring.mappers.HeroEntityMapper;
import academyocean.herocombatgame.spring.model.Hero;
import academyocean.herocombatgame.spring.repository.HeroRepository;
import academyocean.herocombatgame.spring.web.errors.HeroIsDeletedException;
import academyocean.herocombatgame.spring.web.errors.HeroNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
public class HeroService {

    @Autowired
    private HeroRepository heroRepository;

    @Autowired
    private HeroEntityMapper heroEntityMapper;

    public HeroDTO createHero(HeroDTO heroDTO) {
        Hero hero = heroEntityMapper.convertToEntity(heroDTO);
        Hero createdHero = heroRepository.save(hero);
        return heroEntityMapper.convertToDTO(createdHero);
    }


    public HeroDTO getHeroDTOById(String id) {
        Hero foundHero = findHeroById(id);
        return heroEntityMapper.convertToDTO(foundHero);
    }

    public List<HeroDTO> getAllHeroes() {
        List<Hero> allHeroes = heroRepository.findAll();
        List<HeroDTO> dtoList = allHeroes.stream().map(hero -> heroEntityMapper.convertToDTO(hero)).toList();

        return dtoList;
    }

    public HeroPageDTO getHeroes(int page, int size) {
        Pageable pageRequest = PageRequest.of(page, size);

        Page<Hero> pageOne = heroRepository.findAll(pageRequest);
        List<HeroDTO> dtoList = pageOne.getContent().stream().map(hero -> heroEntityMapper.convertToDTO(hero)).toList();

        return new HeroPageDTO(dtoList, page, dtoList.size());
    }

    public void deleteAllHeroes() {
        heroRepository.deleteAll();
    }

    public Hero findHeroById(String id) {
        return heroRepository.findById(id).orElseThrow(() -> new HeroNotFoundException(id));
    }

    public void deleteById(String id) {
        Hero hero = findHeroById(id);
        if (hero.isDeleted()) {
            throw new HeroIsDeletedException(id);
        }
        heroRepository.setDeletedToggle(id, true);
    }

    public HeroDTO updateHero(String id, HeroDTO heroDTO) {
        Hero found = findHeroById(id);
        if (found.isDeleted()) {
            throw new HeroIsDeletedException(id);
        }

        updateBasicFields(heroDTO, found);
        updateAttributes(heroDTO, found);

        Hero saved = heroRepository.save(found);
        return heroEntityMapper.convertToDTO(saved);
    }

    private void updateBasicFields(HeroDTO heroDTO, Hero hero) {
        hero.setName(heroDTO.getName());
        hero.setClassName(heroDTO.getClassName());
    }

    private void updateAttributes(HeroDTO heroDTO, Hero hero) {
        if (heroDTO.getDefensePoints() != null) {
            hero.getAttributes().setDefensePoints(heroDTO.getDefensePoints());
        }
        if (heroDTO.getAttackPoints() != null) {
            hero.getAttributes().setAttackPoints(heroDTO.getAttackPoints());
        }
        if (heroDTO.getHealthPoints() != null) {
            hero.getAttributes().setHealthPoints(heroDTO.getHealthPoints());
        }
    }
}

