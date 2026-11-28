package com.email.writer.controller;

import com.email.writer.dto.EmailRequestDto;
import com.email.writer.service.EmailGeneratorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
public class EmailGeneratorController {

    private final EmailGeneratorService emailGeneratorService;

    public EmailGeneratorController(EmailGeneratorService emailGeneratorService) {
        this.emailGeneratorService = emailGeneratorService;
    }

    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequestDto emailRequest){
        String response = emailGeneratorService.generateEmail(emailRequest);
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }
}
