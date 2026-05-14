package com.homify.Controller;



import com.homify.dao.ContactDao;
import com.homify.Entity.ContactEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*") 
@RestController
@RequestMapping("/api/contact")
public class ContactController {

    @Autowired
    private ContactDao contactDao;

    @PostMapping
    public ContactEntity submitContactForm(@RequestBody ContactEntity contactEntity) {
        return contactDao.save(contactEntity);
    }
}
