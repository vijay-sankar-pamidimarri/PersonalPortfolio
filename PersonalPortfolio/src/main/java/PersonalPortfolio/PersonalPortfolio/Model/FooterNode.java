package PersonalPortfolio.PersonalPortfolio.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class FooterNode {

    @Column(name = "text")
    String text;

    @Column(name = "link")
    String link;
}

