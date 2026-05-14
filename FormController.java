package com.homify.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.homify.Entity.FormEntity;
import com.homify.dao.FormDao;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200") // Allow Angular
public class FormController {

    @Autowired
    private FormDao formDao;

    // ✅ SIGNUP
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody FormEntity form) {

        Map<String, String> response = new HashMap<>();

        // Check if email already exists
        if (formDao.existsByEmail(form.getEmail())) {
            response.put("message", "Email already exists");
            return ResponseEntity.badRequest().body(response);
        }

        // Check password match
        if (!form.getPassword().equals(form.getConfirmPassword())) {
            response.put("message", "Passwords do not match");
            return ResponseEntity.badRequest().body(response);
        }

        // Save user
        formDao.save(form);

        response.put("message", "Signup successful");
        return ResponseEntity.ok(response);
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody FormEntity form) {

        Map<String, String> response = new HashMap<>();

        FormEntity user = formDao.findByEmail(form.getEmail());

        if (user == null) {
            response.put("message", "User not found");
            return ResponseEntity.badRequest().body(response);
        }

        if (!user.getPassword().equals(form.getPassword())) {
            response.put("message", "Invalid password");
            return ResponseEntity.badRequest().body(response);
        }

        response.put("message", "Login successful");
        return ResponseEntity.ok(response);
    }

    // ✅ GET ALL USERS (optional - for testing)
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(formDao.findAll());
    }

    // ✅ DELETE USER (optional)
    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {

        Map<String, String> response = new HashMap<>();

        if (!formDao.existsById(id)) {
            response.put("message", "User not found");
            return ResponseEntity.badRequest().body(response);
        }

        formDao.deleteById(id);
        response.put("message", "User deleted successfully");

        return ResponseEntity.ok(response);
    }
}