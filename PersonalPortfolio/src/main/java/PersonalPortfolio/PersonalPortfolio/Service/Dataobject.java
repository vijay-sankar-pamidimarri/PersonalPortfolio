package PersonalPortfolio.PersonalPortfolio.Service;

import PersonalPortfolio.PersonalPortfolio.Model.*;
import PersonalPortfolio.PersonalPortfolio.Repository.*;
import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class Dataobject {
    @Autowired
    AboutMeRepository aboutMeRepository;
    @Autowired
    DownloadResumeRepository downloadResumeRepository;
    @Autowired
    FooterRepository footerRepository;
    @Autowired
    IntroTableRepository introTableRepository;
    @Autowired
    ProjectsRepository projectsRepository;
    @Autowired
    SkillsTableRepository skillsTableRepository;
    @Autowired
    imageRepo imagerepo;

    @Autowired
    NoticeRepository noticeRepository;

    @Autowired
    JavaMailSender javaMailSender;

    @Autowired
    mailrepo mailrepo;
    public ResponseEntity<String> postData(DataObject dataObject) {

        // AboutMe
        AboutMe aboutMe = dataObject.getAboutMe();
        if (aboutMe.getId() != null && aboutMeRepository.existsById(aboutMe.getId())) {
            AboutMe existing = aboutMeRepository.findById(aboutMe.getId()).orElseThrow();
            existing.setContent(aboutMe.getContent());
            aboutMeRepository.save(existing);
        } else {
            aboutMe.setId(null); // force insert
            aboutMeRepository.save(aboutMe);
        }

        // Resume
        saveResume(dataObject.getDownloadResume());

        // Footer
        Footer footer = dataObject.getFooter();
        if (footer != null) {
            footer.setId(null); // always insert a new footer (or you can check with existsById)
            footerRepository.save(footer);
        }

        // Intro Table
        IntroTable intro = dataObject.getIntroTable();
        if (intro != null) {
            intro.setId(null); // always insert new
            introTableRepository.save(intro);
        }

        // Projects
        Projects project = dataObject.getProjects();
        if (project != null) {
            project.setId(null);
            projectsRepository.save(project);
        }

        // Skills
        SkillsTable skills = dataObject.getSkillsTable();
        if (skills != null) {
            skills.setId(null);
            skillsTableRepository.save(skills);
        }

        // Notice
        Notice notice = dataObject.getNotice();
        if (notice != null) {
            notice.setId(null);
            noticeRepository.save(notice);
        }

        return new ResponseEntity<>("Saved Successfully", HttpStatus.OK);
    }


    public ResponseEntity<DataObject> getAll() {
        DataObject dto = new DataObject();

        log.info("Fetching AboutMe...");
        var aboutMe = aboutMeRepository.findTopByOrderByIdDesc();
        log.info("AboutMe: {}", aboutMe);
        dto.setAboutMe(aboutMe);

        log.info("Fetching IntroTable...");
        var intro = introTableRepository.findTopByOrderByIdDesc();
        log.info("IntroTable: {}", intro);
        dto.setIntroTable(intro);

        log.info("Fetching Projects...");
        var projects = projectsRepository.findTopByOrderByIdDesc();
        log.info("Projects: {}", projects);
        dto.setProjects(projects);

        log.info("Fetching Footer...");
        Footer footer = footerRepository.findTopByOrderByIdDesc();
        if (footer != null && footer.getNodes() != null) {
            log.info("Footer nodes size: {}", footer.getNodes().size());
            dto.setFooter(footer);
        } else {
            log.warn("Footer is null or has no nodes.");
        }

        log.info("Fetching SkillsTable...");
        var skills = skillsTableRepository.findTopByOrderByIdDesc();
        log.info("SkillsTable: {}", skills);
        dto.setSkillsTable(skills);

        log.info("Fetching DownloadResume...");
        var resume = downloadResumeRepository.findTopByOrderByIdDesc();
        log.info("DownloadResume: {}", resume);
        dto.setDownloadResume(resume);

        log.info("Fetching Notice...");
        var notice = noticeRepository.findTopByOrderByIdDesc();
        log.info("Notice: {}", notice);
        dto.setNotice(notice);

        return new ResponseEntity<>(dto, HttpStatus.OK);
    }


    public ResponseEntity<Projects> getLatestProjects() {
       return new ResponseEntity<>(projectsRepository.findTopByOrderByIdDesc(),HttpStatus.OK);
    }

    public void saveImg(ImageStorage img) {
        imagerepo.save(img);
    }

    public ImageStorage getImage(int id) {
        Optional<ImageStorage> img=imagerepo.findById(id);
        if(img!=null){
            return img.get();
        }
        return null;
    }

    public List<Footer> getAllFooter() {
        return footerRepository.findAll();
    }

    public String senMailToUser(mail mail) {
        SimpleMailMessage msg=new SimpleMailMessage();
        msg.setFrom(mail.getMail());
        msg.setSubject(mail.getSub());
        String body = "Hi Vijay Sankar,\n\n" +
                "You have received a new message from your portfolio website.\n\n" +
                "Sender Email: " + mail.getMail() + "\n" +
                "Sender Name: "  + "\n\n" +
                "Message:\n" +
                mail.getDescr() + "\n\n" +
                "Regards,\n" +
                "Your Portfolio System";

        msg.setText(body);
        msg.setFrom("springprojectcrickbuzz@gmail.com");
        msg.setTo("sankerpamidimarri@gmail.com");

        mailrepo.save(mail);
        javaMailSender.send(msg);
        return "Email Sent";
    }

    public DownloadResume saveResume(DownloadResume downloadResume){
        log.info("This is for the Download resume "+downloadResume.getFileName());
        return downloadResumeRepository.save(downloadResume);
    }
}
