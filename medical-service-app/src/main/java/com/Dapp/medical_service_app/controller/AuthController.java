package com.Dapp.medical_service_app.controller;

import com.Dapp.medical_service_app.dto.LoginRequest;
import com.Dapp.medical_service_app.model.User;
import com.Dapp.medical_service_app.repo.UserRepository;
import com.Dapp.medical_service_app.service.UserService;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    UserService service;
    UserRepository repo;
    @Autowired
    public AuthController(UserService service,UserRepository repo){
        this.service=service;
        this.repo=repo;
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        User user = service.getUserByEmail(loginRequest.getEmail());

        if (user != null && user.getPassword().equals(loginRequest.getPassword())) {
            // Simulate JWT token (if needed) or return user data directly
            return ResponseEntity.ok(user); // Send user details as response
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }
    }

    @PostMapping("/signup")
    public User signup(@RequestBody User user){
        user.setRole("ROLE_USER");
        return service.addUser(user);
    }
    @PostMapping("/google-login")
    public ResponseEntity<?> googleLogin(@RequestBody Map<String, String> request) {
        String idTokenString = request.get("credential");
        System.out.println("Received ID token: " + idTokenString);

        try {
            GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier
                    .Builder(new NetHttpTransport(), new JacksonFactory())
                    .setAudience(Collections.singletonList("658755635715-l24e66he12rlddi22nmn66tt2uqb004l.apps.googleusercontent.com"))
                    .build();

            GoogleIdToken idToken = verifier.verify(idTokenString);
            if (idToken != null) {
                GoogleIdToken.Payload payload = idToken.getPayload();
                String email = payload.getEmail();
                String name = (String) payload.get("name");

                System.out.println("Verified Email: " + email);
                System.out.println("User Name: " + name);

                User user = repo.findByEmail(email);
                if (user == null) {
                    user = new User();
                    user.setEmail(email);
                    user.setName(name);
                    user.setRole("ROLE_USER");
                    user = repo.save(user);
                    System.out.println("New user created: " + user.getEmail());
                }

                return ResponseEntity.ok(user);
            } else {
                System.err.println("Invalid ID token");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid ID token.");
            }
        } catch (Exception e) {
            e.printStackTrace(); // this is very important for debugging
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error verifying ID token.");
        }
    }



}
