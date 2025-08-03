package PersonalPortfolio.PersonalPortfolio.Model;

import PersonalPortfolio.PersonalPortfolio.Service.Dataobject;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
public class DataObject {
    AboutMe aboutMe;
    DownloadResume downloadResume;
    Footer footer;
    IntroTable introTable;
    Projects projects;
    SkillsTable skillsTable;
    Notice notice;
}
