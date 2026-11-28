package com.email.writer.service;

import com.email.writer.dto.EmailRequestDto;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class EmailGeneratorService {

    public String generateEmail(EmailRequestDto emailRequestDto){
        String prompt = buildPrompt(emailRequestDto);
        Map<String, Object> requestBody = Map.of(
                "contents", new Object[]{
                        Map.of(
                                "parts", new Object[]{
                                         Map.of(
                                                 "text", prompt
                                         )}
                        )}
        );
    }

    private String buildPrompt(EmailRequestDto emailRequestDto) {
        StringBuilder prompt = new StringBuilder();
        prompt.append("Generate a professional email reply for the following email content. Please don't include the subject line.");
        if(emailRequestDto.getTone() != null && !emailRequestDto.getTone().isEmpty()){
            prompt.append("Use a ").append(emailRequestDto.getTone()).append(" tone.");
        }
        prompt.append("\n Original email: \n").append(emailRequestDto.getContent());
        return prompt.toString();

    }
}
