package PersonalPortfolio.PersonalPortfolio.Repository;

import PersonalPortfolio.PersonalPortfolio.Model.IntroTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IntroTableRepository extends JpaRepository<IntroTable, Long> {

    IntroTable findTopByOrderByIdDesc();
}
