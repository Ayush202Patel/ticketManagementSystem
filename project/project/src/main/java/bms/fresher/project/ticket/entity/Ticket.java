package bms.fresher.project.ticket.entity;

import bms.fresher.project.ticket.enums.TicketPriority;
import bms.fresher.project.ticket.enums.TicketStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "Ticket")
public class Ticket {
    @Id private String id;

    private String title;
    private String description;
    private String createdBy;

    private TicketPriority priority;
    private TicketStatus status;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
    private LocalDateTime closedAt;
}
