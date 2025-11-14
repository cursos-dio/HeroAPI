package fernando.hero.com.HeroAPI.repository;

import fernando.hero.com.HeroAPI.model.Hero;
import org.springframework.data.jpa.repository.JpaRepository; // <- ADICIONE ESTE IMPORT
import org.springframework.stereotype.Repository;

@Repository
public interface HeroRepository extends JpaRepository<Hero, Long> {
    // Não precisa criar nenhum método!
    // O Spring Data JPA já fornece:
    // - findAll()
    // - findById()
    // - save()
    // - deleteById()
    // - count()
    // - existsById()
    // E muitos outros...
}