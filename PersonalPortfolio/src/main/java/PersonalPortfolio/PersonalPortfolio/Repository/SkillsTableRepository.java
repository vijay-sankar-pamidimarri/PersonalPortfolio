package PersonalPortfolio.PersonalPortfolio.Repository;

import PersonalPortfolio.PersonalPortfolio.Model.SkillsTable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillsTableRepository extends JpaRepository<SkillsTable, Long> {
    SkillsTable findTopByOrderByIdDesc();
}
