package com.email.writer.dto;

import lombok.Data;

@Data
public class EmailRequestDto {
    private String content;
    private String tone;
}
