package fernando.hero.com.HeroAPI.controller;

import fernando.hero.com.HeroAPI.model.Hero;
import fernando.hero.com.HeroAPI.service.HeroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/heroes")
@Tag(name = "Heroes", description = "API para gerenciamento de heróis")
public class HeroController {

    private final HeroService heroService;

    public HeroController(HeroService heroService) {
        this.heroService = heroService;
    }

    @GetMapping
    @Operation(summary = "Lista todos os heróis", description = "Retorna uma lista com todos os heróis cadastrados")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    public ResponseEntity<List<Hero>> findAll() {
        List<Hero> heroes = heroService.findAll();
        return ResponseEntity.ok(heroes);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca herói por ID", description = "Retorna um herói específico pelo seu ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Herói encontrado"),
            @ApiResponse(responseCode = "404", description = "Herói não encontrado")
    })
    public ResponseEntity<Hero> findById(@PathVariable Long id) {
        Hero hero = heroService.findById(id);
        return ResponseEntity.ok(hero);
    }

    @PostMapping
    @Operation(summary = "Cria novo herói", description = "Cadastra um novo herói no sistema")
    @ApiResponse(responseCode = "201", description = "Herói criado com sucesso")
    public ResponseEntity<Hero> create(@RequestBody Hero heroToCreate) {
        Hero createdHero = heroService.create(heroToCreate);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdHero);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza herói", description = "Atualiza os dados de um herói existente")
    @ApiResponse(responseCode = "200", description = "Herói atualizado com sucesso")
    public ResponseEntity<Hero> update(@PathVariable Long id, @RequestBody Hero heroToUpdate) {
        Hero updatedHero = heroService.update(id, heroToUpdate);
        return ResponseEntity.ok(updatedHero);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui herói", description = "Remove um herói do sistema")
    @ApiResponse(responseCode = "204", description = "Herói excluído com sucesso")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        heroService.delete(id);
        return ResponseEntity.noContent().build();
    }
}