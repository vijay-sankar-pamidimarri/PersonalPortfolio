package PersonalPortfolio.PersonalPortfolio.Model;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table
public class SkillsTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title; // Example: "Frontend", "Backend"

    @ElementCollection
    private List<String> skills; // e.g., ["Java", "React"]

    // Getters and setters
}
