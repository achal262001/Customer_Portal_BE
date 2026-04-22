package com.example.Custmore.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MessageResponse {
    private Long messageId;
    private Long ticketId;
    private String sender;
    private String senderName;
    private String text;
    private String sentAt;
}
