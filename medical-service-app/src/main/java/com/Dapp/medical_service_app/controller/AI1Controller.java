package com.Dapp.medical_service_app.controller;

import com.Dapp.medical_service_app.model.Doctor;
import com.Dapp.medical_service_app.service.DoctorService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.MimeType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.ai.openai.OpenAiChatModel;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class AI1Controller {
    private OpenAiChatModel chatModel;
    private DoctorService doctorService;
    private ChatClient chatClient;
    private static final Map<String, String> specializationMap = Map.ofEntries(
            Map.entry("fever", "General Physician"),
            Map.entry("cold", "General Physician"),
            Map.entry("cough", "General Physician"),
            Map.entry("skin", "Dermatologist"),
            Map.entry("allergy", "Dermatologist"),
            Map.entry("heart", "Cardiologist"),
            Map.entry("chest pain", "Cardiologist"),
            Map.entry("diabetes", "Endocrinologist"),
            Map.entry("eye", "Ophthalmologist"),
            Map.entry("ear", "ENT Specialist")
    );

    @Autowired
    public AI1Controller(OpenAiChatModel chatModel,DoctorService doctorService,ChatClient.Builder builder){
        this.chatModel=chatModel;
        this.doctorService=doctorService;
        this.chatClient=builder.build();
    }
    @GetMapping("/ask-ai/{message}")
    public ResponseEntity<?> getDoctorsBasedOnAI(@PathVariable String message) {
        String aiResponse = chatModel.call(message); // AI output
        String specialization = detectSpecializationFromAIResponse(aiResponse); // derived from text

        List<Doctor> doctors = doctorService.getDoctorsBySpecialization(specialization);
        System.out.println(specialization);
        Map<String, Object> result = new HashMap<>();
        result.put("aiResponse", aiResponse);
        result.put("detectedSpecialization", specialization);
        result.put("recommendedDoctors", doctors);

        return ResponseEntity.ok(result);
    }

    private String detectSpecializationFromAIResponse(String aiResponse) {
        for (Map.Entry<String, String> entry : specializationMap.entrySet()) {
            if (aiResponse.toLowerCase().contains(entry.getKey().toLowerCase())) {
                return entry.getValue();
            }
        }
        return "General Physician"; // default fallback
    }

    @PostMapping("/ai/image-analyze")
    public ResponseEntity<?> analyzeImageWithAI(@RequestParam("image") MultipartFile file, @RequestParam("message") String userMessage) throws IOException {
        String type=file.getContentType();
        MimeType mimeType= MimeTypeUtils.parseMimeType(type);

        String responseBody  = chatClient.prompt().user(us-> us.text(userMessage)
                        .media(mimeType,file.getResource())).
                call().
                content();


        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(responseBody);
        String aiResponse = root.path("choices").get(0).path("message").path("content").asText();

        // Extract specialization from AI's response
        String specialization = detectSpecializationFromAIResponse(aiResponse);
        List<Doctor> doctors = doctorService.getDoctorsBySpecialization(specialization);

        // Return both AI output and doctor list
        Map<String, Object> result = new HashMap<>();
        result.put("aiResponse", aiResponse);
        result.put("detectedSpecialization", specialization);
        result.put("recommendedDoctors", doctors);

        return ResponseEntity.ok(result);
    }

//    public String getResponse(@PathVariable String message){
//        return chatModel.call(message);
//    }

}
