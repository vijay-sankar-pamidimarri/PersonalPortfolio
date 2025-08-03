package PersonalPortfolio.PersonalPortfolio.Repository;

import PersonalPortfolio.PersonalPortfolio.Model.mail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface mailrepo extends JpaRepository<mail,Integer> {
}
