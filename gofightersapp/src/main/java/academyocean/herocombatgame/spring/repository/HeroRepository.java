package academyocean.herocombatgame.spring.repository;

import academyocean.herocombatgame.spring.model.ClassType;
import academyocean.herocombatgame.spring.model.Hero;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Transactional
public interface HeroRepository extends JpaRepository<Hero, String> {

    @Modifying
    @Query("Update Hero set name = (:newName) where id = (:id)")
    void updateHeroName(@Param("id") String id, @Param("newName") String newName);

    @Modifying
    @Query(value = "Update Hero set className = (:className) where id = (:id)")
    void updateByClassName(@Param("id") String id, ClassType className);

    @Modifying
    @Query("Update Hero h set h.deleted = (:deleted) where h.id = (:id)")
    void setDeletedToggle(@Param("id") String id, @Param("deleted") boolean deleted);

    List<Hero> findHeroByName(@Param("name") String name);

    List<Hero> findHeroesByClassName(ClassType className);
}