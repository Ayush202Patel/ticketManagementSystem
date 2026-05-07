package bms.fresher.project.ticket.dto.response;

import java.time.LocalDateTime;

public record CommentResponse(
        String id,
        String ticketId,
        String message,
        String commentedBy,
        LocalDateTime commentedAt
){}
