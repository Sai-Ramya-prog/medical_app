package com.Dapp.medical_service_app.controller;

import com.Dapp.medical_service_app.model.User;
import com.Dapp.medical_service_app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


@RestController
public class UserController {
    private  final UserService service;
    @Autowired
    public UserController(UserService service){
     this.service=service;
    }



    @PostMapping("/user")
    public User saveUser(@RequestBody User user){
      return  service.addUser(user);
    }
    @GetMapping("/users")
    public List<User> getAllUsers(){
        return service.getAllUsers();
    }

    @GetMapping("/user/{id}")
    public User getUser(@PathVariable int id){
        return service.getUserByID(id);
    }

    @DeleteMapping("/user/{id}")
    public User deleteUser(@PathVariable int id){
        return service.deleteUser(id);
    }

    @PutMapping("/user/{id}")
    public User updateUser(@PathVariable int id,@RequestBody User user){
        return service.updateUser(id,user);
    }

    @PutMapping("/user/{id}/photo")
    public ResponseEntity<String> uploadPhoto(@PathVariable int id, @RequestParam("file") MultipartFile file) {
        try {
            User user = service.getUserByID(id);
            user.setPhoto(file.getBytes());
            service.addUser(user); // make sure your service has a saveUser(User user) method
            return ResponseEntity.ok("Photo uploaded successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Upload failed.");
        }
    }


    @GetMapping("/user/{id}/photo")
    public ResponseEntity<byte[]> getUserPhoto(@PathVariable int id) {
        User user = service.getUserByID(id);
        byte[] imageData = user.getPhoto();
        if (imageData == null) {
            return ResponseEntity.notFound().build();
        }

        HttpHeaders headers = new HttpHeaders();
        String contentType = detectImageType(imageData); // helper function
        headers.setContentType(MediaType.parseMediaType(contentType));
        return new ResponseEntity<>(imageData, headers, HttpStatus.OK);
    }

    private String detectImageType(byte[] imageBytes) {
        if (imageBytes.length >= 3 &&
                imageBytes[0] == (byte) 0xFF &&
                imageBytes[1] == (byte) 0xD8 &&
                imageBytes[2] == (byte) 0xFF) {
            return "image/jpeg";
        } else if (imageBytes.length >= 8 &&
                imageBytes[0] == (byte) 0x89 &&
                imageBytes[1] == (byte) 0x50) {
            return "image/png";
        } else {
            return "application/octet-stream";
        }
    }















}
