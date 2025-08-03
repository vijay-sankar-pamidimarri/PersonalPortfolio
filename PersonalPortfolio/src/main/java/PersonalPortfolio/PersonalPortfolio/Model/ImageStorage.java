package PersonalPortfolio.PersonalPortfolio.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ImageStorage {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    int id;
    @Lob
    byte[] image;
}
