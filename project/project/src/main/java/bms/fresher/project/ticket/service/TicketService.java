package bms.fresher.project.ticket.service;


import bms.fresher.project.ticket.dto.request.TicketRequest;
import bms.fresher.project.ticket.dto.response.TicketResponse;
import bms.fresher.project.ticket.entity.Ticket;
import bms.fresher.project.ticket.enums.TicketStatus;

import java.util.List;

public interface TicketService {

    TicketResponse createTicket(TicketRequest ticketRequest);

    TicketResponse getTicket(String id);

    List<TicketResponse> getAll();

    String deleteTicket(String id);

    TicketResponse updateStatus(String id, TicketStatus status);
}
