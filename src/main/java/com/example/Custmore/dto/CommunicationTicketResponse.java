package com.example.Custmore.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CommunicationTicketResponse {
    private Long ticketId;
    private String title;
    private String status;
    private String clientName;
    private String lastMessage;
    private String lastMessageAt;
    private int unreadCount;
}
