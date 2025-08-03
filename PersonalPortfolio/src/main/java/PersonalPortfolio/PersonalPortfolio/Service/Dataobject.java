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
        aboutMeRepository.save(dataObject.getAboutMe());
        saveResume(dataObject.getDownloadResume());
        footerRepository.save(dataObject.getFooter());
        introTableRepository.save(dataObject.getIntroTable());
        projectsRepository.save(dataObject.getProjects());
        skillsTableRepository.save(dataObject.getSkillsTable());
        noticeRepository.save(dataObject.getNotice());

        return new ResponseEntity<>("Saved SucessFully ", HttpStatusCode.valueOf(200));
    }

    public ResponseEntity<DataObject> getAll(){
        DataObject dto = new DataObject();

        dto.setAboutMe(aboutMeRepository.findTopByOrderByIdDesc());
        dto.setIntroTable(introTableRepository.findTopByOrderByIdDesc());
        dto.setProjects(projectsRepository.findTopByOrderByIdDesc());
        dto.setFooter(footerRepository.findTopByOrderByIdDesc());
        dto.setSkillsTable(skillsTableRepository.findTopByOrderByIdDesc());
        dto.setDownloadResume(downloadResumeRepository.findTopByOrderByIdDesc());
        log.info("Yhis is The Service class "+ footerRepository.findTopByOrderByIdDesc().getNodes().size());
        dto.setNotice(noticeRepository.findTopByOrderByIdDesc());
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
