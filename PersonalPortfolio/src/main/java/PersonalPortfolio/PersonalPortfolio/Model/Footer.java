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
public class Footer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ElementCollection
    @CollectionTable(
            name = "footer_node",
            joinColumns = @JoinColumn(name = "footer_id")
    )
    List<FooterNode> nodes;
}