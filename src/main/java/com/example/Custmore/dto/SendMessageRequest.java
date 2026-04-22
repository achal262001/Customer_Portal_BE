package com.example.Custmore.dto;

import lombok.Data;

@Data
public class SendMessageRequest {
    private String sender;
    private String name;
    private String text;
}
