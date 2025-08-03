package PersonalPortfolio.PersonalPortfolio.Repository;

import PersonalPortfolio.PersonalPortfolio.Model.Notice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoticeRepository extends JpaRepository<Notice,Integer> {
    Notice findTopByOrderByIdDesc();
}
