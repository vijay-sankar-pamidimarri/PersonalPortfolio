package PersonalPortfolio.PersonalPortfolio.Controller;

import PersonalPortfolio.PersonalPortfolio.Model.*;
import PersonalPortfolio.PersonalPortfolio.Repository.imageRepo;
import PersonalPortfolio.PersonalPortfolio.Service.Dataobject;
import com.sun.net.httpserver.Headers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/Personal-portfolio")
public class DataObjects {

    Dataobject dataobjectService;
    @Autowired
    DataObjects(Dataobject dataobjectService){
        this.dataobjectService=dataobjectService;
    }
   @Autowired
   imageRepo imagerepo;
    @PostMapping("/add-Data")
    public ResponseEntity<String> postData(@RequestBody DataObject dataObject){
         return dataobjectService.postData(dataObject);
    }

    @GetMapping("/test")
    public String test(){
        return "This Application Is Working";
    }

    @GetMapping("/latest-one")
    public ResponseEntity<DataObject> getLatest(){
        return dataobjectService.getAll();
    }

    @GetMapping("/get-projects")
    public ResponseEntity<Projects> getAllProjects(){
        return dataobjectService.getLatestProjects();
    }

    @PostMapping("/Test-image-add")
    public String addImage(@RequestParam("file") MultipartFile file) throws IOException {
        ImageStorage img=new ImageStorage();
        img.setImage(file.getBytes());
        dataobjectService.saveImg(img);
        return "ImageSavedSucessFully";
    }

    @GetMapping("/get-image/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable int id){
         ImageStorage img=dataobjectService.getImage(id);
        HttpHeaders headers=new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_PNG);
        return new ResponseEntity<>(img.getImage(),headers, HttpStatus.OK);
    }


    @GetMapping("/check-footer")
    public List<Footer> getAllFooter(){
        return dataobjectService.getAllFooter();
    }

    @PostMapping("/send-mail")
    public String senMailToUser(@RequestBody mail mail){
       return dataobjectService.senMailToUser(mail);
    }
}
