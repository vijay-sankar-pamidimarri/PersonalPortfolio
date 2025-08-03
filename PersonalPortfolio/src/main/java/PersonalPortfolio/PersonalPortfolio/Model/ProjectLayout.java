package PersonalPortfolio.PersonalPortfolio.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class ProjectLayout {
    private String head;

    @Lob
    private String image; // Image URL or base64

    @Column(length = 10000)
    private String description;

    // Getters and setters
    String Link;
}
