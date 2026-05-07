package bms.fresher.project.ticket.dto.response;

public record TicketResponse(
        String id, String title, String description, bms.fresher.project.ticket.enums.TicketStatus status,
        java.time.LocalDateTime createdAt, java.time.LocalDateTime updatedAt, java.time.LocalDateTime at,
        java.time.LocalDateTime closedAt){}
