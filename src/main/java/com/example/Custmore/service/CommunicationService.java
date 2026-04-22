package com.example.Custmore.service;

import com.example.Custmore.dto.CommunicationTicketResponse;
import com.example.Custmore.dto.MessageResponse;
import com.example.Custmore.dto.NotificationResponse;
import com.example.Custmore.dto.SendMessageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CommunicationService {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    // In-memory store for messages (keyed by ticketId)
    private final Map<Long, List<MessageResponse>> messageStore = new ConcurrentHashMap<>();
    private final AtomicLong messageIdSeq = new AtomicLong(100);

    public CommunicationService() {
        messageStore.put(1L, new ArrayList<>(List.of(
                MessageResponse.builder().messageId(1L).ticketId(1L)
                        .sender("client").senderName("Client 2")
                        .text("Calendar save is failing with a 400 error on UAT. Please advise.")
                        .sentAt("2025-09-19T09:00:00").build(),
                MessageResponse.builder().messageId(2L).ticketId(1L)
                        .sender("agent").senderName("Nikita")
                        .text("Acknowledged. We are investigating the issue.")
                        .sentAt("2025-09-19T10:15:00").build()
        )));
        messageStore.put(2L, new ArrayList<>(List.of(
                MessageResponse.builder().messageId(3L).ticketId(2L)
                        .sender("client").senderName("Client 1")
                        .text("The forecast generated but is not visible on the Prod UI.")
                        .sentAt("2025-12-23T08:30:00").build()
        )));
        messageStore.put(8L, new ArrayList<>(List.of(
                MessageResponse.builder().messageId(4L).ticketId(8L)
                        .sender("client").senderName("Client 1")
                        .text("Complete loading is failing in TMS on Prod. This is a blocker.")
                        .sentAt("2026-03-23T11:00:00").build(),
                MessageResponse.builder().messageId(5L).ticketId(8L)
                        .sender("agent").senderName("Shyam")
                        .text("Raised with the dev team. Fix is being deployed.")
                        .sentAt("2026-03-23T13:45:00").build()
        )));
    }

    public List<CommunicationTicketResponse> getTickets(String status, Long clientId) {
        return List.of(
                CommunicationTicketResponse.builder()
                        .ticketId(1L).title("Calendar Save Fails with 400 Error")
                        .status("In Progress").clientName("Client 2")
                        .lastMessage("Acknowledged. We are investigating the issue.")
                        .lastMessageAt("2025-09-19T10:15:00").unreadCount(0).build(),
                CommunicationTicketResponse.builder()
                        .ticketId(2L).title("Generated Forecast Not Visible on UI")
                        .status("Open").clientName("Client 1")
                        .lastMessage("The forecast generated but is not visible on the Prod UI.")
                        .lastMessageAt("2025-12-23T08:30:00").unreadCount(1).build(),
                CommunicationTicketResponse.builder()
                        .ticketId(8L).title("Complete Loading Fails in TMS")
                        .status("In Progress").clientName("Client 1")
                        .lastMessage("Raised with the dev team. Fix is being deployed.")
                        .lastMessageAt("2026-03-23T13:45:00").unreadCount(0).build()
        );
    }

    public List<MessageResponse> getMessages(Long ticketId) {
        return messageStore.getOrDefault(ticketId, List.of());
    }

    public MessageResponse sendMessage(Long ticketId, SendMessageRequest request) {
        MessageResponse msg = MessageResponse.builder()
                .messageId(messageIdSeq.incrementAndGet())
                .ticketId(ticketId)
                .sender(request.getSender())
                .senderName(request.getName())
                .text(request.getText())
                .sentAt(LocalDateTime.now().format(FORMATTER))
                .build();
        messageStore.computeIfAbsent(ticketId, k -> new ArrayList<>()).add(msg);
        return msg;
    }

    public List<NotificationResponse> getNotifications() {
        return List.of(
                NotificationResponse.builder()
                        .notificationId(1L).type("TICKET_ASSIGNED")
                        .message("Ticket #8 has been assigned to you")
                        .referenceId("8").read(false)
                        .createdAt("2026-04-21T09:15:00").build(),
                NotificationResponse.builder()
                        .notificationId(2L).type("STATUS_CHANGED")
                        .message("Ticket #14 status changed to In Progress")
                        .referenceId("14").read(false)
                        .createdAt("2026-04-21T10:30:00").build(),
                NotificationResponse.builder()
                        .notificationId(3L).type("NEW_MESSAGE")
                        .message("New message on Ticket #2 from Client 1")
                        .referenceId("2").read(true)
                        .createdAt("2026-04-20T14:00:00").build()
        );
    }
}
