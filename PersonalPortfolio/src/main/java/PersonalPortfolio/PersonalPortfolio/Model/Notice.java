package PersonalPortfolio.PersonalPortfolio.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table
public class Notice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "notice_notes", joinColumns = @JoinColumn(name = "notice_id"))
    List<Notes> li;

}
