package com.email.writer.controller;

import com.email.writer.dto.EmailRequestDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/email")
public class EmailGeneratorController {

    @GetMapping
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequestDto emailRequest){
        return ResponseEntity.status(HttpStatus.OK).body("");
    }
}
