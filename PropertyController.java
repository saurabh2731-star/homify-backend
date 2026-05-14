package com.homify.Controller;



import com.homify.Entity.Property;
import com.homify.dao.PropertyDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;




@RestController
@RequestMapping("/api/properties")
@CrossOrigin(origins = "*")  // To allow cross-origin requests from your Angular frontend
public class PropertyController {

    @Autowired
    private PropertyDao dao;

    @PostMapping("/submit")
    public Property submitPropertyForm(@RequestBody Property property) {
        return dao.save(property);
    }
}

