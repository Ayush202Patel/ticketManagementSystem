package bms.fresher.project.ticket.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(value = "Comment")
public class Comment {
    @Id
    private String id;

    private String ticketId;
    private String userId;
    private String comment;
    private String commentedBy;

    @CreatedDate
    private LocalDateTime commentedAt;
}
