package PersonalPortfolio.PersonalPortfolio.Repository;

import PersonalPortfolio.PersonalPortfolio.Model.DownloadResume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DownloadResumeRepository extends JpaRepository<DownloadResume, Long> {

    DownloadResume findTopByOrderByIdDesc();
}