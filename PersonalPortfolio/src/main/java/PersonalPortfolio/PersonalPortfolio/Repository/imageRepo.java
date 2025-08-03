package PersonalPortfolio.PersonalPortfolio.Repository;

import PersonalPortfolio.PersonalPortfolio.Model.ImageStorage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface imageRepo extends JpaRepository<ImageStorage, Integer> {
}
