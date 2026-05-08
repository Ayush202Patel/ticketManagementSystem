package bms.fresher.project.ticket.controller;

import bms.fresher.project.ticket.dto.request.TicketRequest;
import bms.fresher.project.ticket.dto.response.TicketResponse;
import bms.fresher.project.ticket.entity.Ticket;
import bms.fresher.project.ticket.enums.TicketStatus;
import bms.fresher.project.ticket.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class TicketController {
    @Autowired
    TicketService ticketService;
    @PostMapping("/create")
    public TicketResponse createTicket(@RequestBody TicketRequest ticketRequest) {
        return ticketService.createTicket(ticketRequest);
    }

    @GetMapping("/ticket/{id}")
    public TicketResponse getTicket(@PathVariable String id) {
        return ticketService.getTicket(id);
    }

    @GetMapping("/tickets")
    public List<TicketResponse> getTickets() {
        return ticketService.getAll();
    }

    @DeleteMapping("/ticket/delete/{id}")
    public String deleteTicket(@PathVariable String id) {
        return ticketService.deleteTicket(id);
    }

    @PatchMapping("/ticket/update/{id}")
    public TicketResponse updateStatus(
            @PathVariable String id,
            @RequestParam TicketStatus status) {
        TicketResponse response = ticketService.updateStatus(id, status);
        return response;
    }
}
