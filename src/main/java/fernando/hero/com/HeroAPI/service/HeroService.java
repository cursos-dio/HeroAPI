package fernando.hero.com.HeroAPI.service;

import fernando.hero.com.HeroAPI.model.Hero; // <- ADICIONE ESTE IMPORT
import fernando.hero.com.HeroAPI.repository.HeroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // <- ADICIONE ESTE IMPORT

import java.util.List; // <- ADICIONE ESTE IMPORT
import java.util.NoSuchElementException; // <- ADICIONE ESTE IMPORT

@Service
public class HeroService {

    private final HeroRepository heroRepository;

    // Injeção de Dependência via construtor (melhor prática no Spring)
    public HeroService(HeroRepository heroRepository) {
        this.heroRepository = heroRepository;
    }

    // --- READ (Buscar Todos) ---
    public List<Hero> findAll() { // <- CORRIGIDO: era "puiblic"
        return heroRepository.findAll();
    }

    // --- READ (Buscar por ID) ---
    // Usamos @Transactional(readOnly = true) para otimizar operações de leitura
    @Transactional(readOnly = true)
    public Hero findById(Long id) {
        // O orElseThrow() é do Optional e garante que, se não encontrar, lança uma exceção
        return heroRepository.findById(id).orElseThrow(() ->
                new NoSuchElementException("Herói não encontrado com o ID: " + id));
    }

    // --- CREATE (Criar) ---
    // O @Transactional garante que a operação seja tratada como uma transação de banco
    @Transactional
    public Hero create(Hero heroToCreate) {
        // Validação simples: Garante que o ID seja nulo na criação para que o banco gere um novo
        if (heroToCreate.getId() != null) {
            throw new IllegalArgumentException("O ID do Herói deve ser nulo para uma nova criação.");
        }
        return heroRepository.save(heroToCreate);
    }

    // --- UPDATE (Atualizar) ---
    @Transactional
    public Hero update(Long id, Hero heroToUpdate) {
        // 1. Verifica se o herói existe
        Hero dbHero = findById(id);

        // 2. Atualiza os dados do herói encontrado com os dados do DTO/objeto de entrada
        dbHero.setName(heroToUpdate.getName());
        dbHero.setHeroClass(heroToUpdate.getHeroClass());
        dbHero.setLevel(heroToUpdate.getLevel());
        dbHero.setSpecialPower(heroToUpdate.getSpecialPower());

        // 3. Salva (o JPA entende que é uma atualização porque o ID já existe)
        return heroRepository.save(dbHero);
    }

    // --- DELETE (Excluir) ---
    @Transactional
    public void delete(Long id) {
        // Reutiliza o método findById para garantir que o herói exista antes de deletar
        findById(id);
        heroRepository.deleteById(id);
    }
}