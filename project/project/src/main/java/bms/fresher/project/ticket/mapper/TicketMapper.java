package bms.fresher.project.ticket.mapper;

import bms.fresher.project.ticket.dto.request.TicketRequest;
import bms.fresher.project.ticket.dto.response.TicketResponse;
import bms.fresher.project.ticket.entity.Ticket;
import bms.fresher.project.ticket.enums.TicketStatus;
import org.springframework.stereotype.Component;

@Component
public class TicketMapper {
    public Ticket toEntity(TicketRequest ticketRequest) {
        Ticket ticket = new Ticket();
        ticket.setTitle(ticketRequest.title());
        ticket.setDescription(ticketRequest.description());
        ticket.setCreatedBy(ticketRequest.CreatedBy());
        ticket.setPriority(ticketRequest.priority());
        ticket.setStatus(TicketStatus.OPEN);
        return ticket;
    }
    public TicketResponse toResponse(Ticket ticket) {
        return new TicketResponse(
            ticket.getId(),
            ticket.getTitle(),
            ticket.getDescription(),
            ticket.getStatus(),
            ticket.getCreatedAt(),
            ticket.getUpdatedAt(),
            ticket.getCreatedAt(),
            ticket.getClosedAt()
        );
    }
}
