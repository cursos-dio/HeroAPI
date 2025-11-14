package fernando.hero.com.HeroAPI.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity  // <- ADICIONE ESTA
@Data    // <- ADICIONE ESTA (gera getters, setters, toString, equals, hashCode)
@NoArgsConstructor  // ← ADICIONE ESTA (construtor sem argumentos)
@AllArgsConstructor // ← ADICIONE ESTA (construtor com todos os argumentos)
public class Hero {

    // Chave primária
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Atributos do herói
    private String name;
    private String heroClass; // Ex: Mago, Guerreiro, Arqueiro
    private Integer level;
    private String specialPower; // Ex: Cura, Explosão de Fogo, Invisibilidade

}
