package bms.fresher.project.ticket.service.impl;

import bms.fresher.project.ticket.dto.request.TicketRequest;
import bms.fresher.project.ticket.dto.response.TicketResponse;
import bms.fresher.project.ticket.entity.Ticket;
import bms.fresher.project.ticket.enums.TicketStatus;
import bms.fresher.project.ticket.mapper.TicketMapper;
import bms.fresher.project.ticket.repository.TicketRepository;
import bms.fresher.project.ticket.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TicketServiceImpl implements TicketService {
    @Autowired TicketRepository ticketRepository;
    @Autowired TicketMapper ticketMapper;

    @Override
    public TicketResponse createTicket(TicketRequest ticketRequest) {
        Ticket ticket =ticketMapper.toEntity(ticketRequest);
        Ticket saved=ticketRepository.save(ticket);
        return ticketMapper.toResponse(saved);
    }

    @Override
    public TicketResponse getTicket(String id) {
        Ticket result= ticketRepository.findById(id).get();
        TicketResponse ticketResponse=ticketMapper.toResponse(result);
        return ticketResponse;
    }

    @Override
    public List<TicketResponse> getAll() {
        List<Ticket> tickets= ticketRepository.findAll();
        List<TicketResponse> result = new ArrayList<>();
        for(Ticket ticket:tickets){
            TicketResponse response=ticketMapper.toResponse(ticket);
            result.add(response);
        }
        return result;
    }

    @Override
    public String deleteTicket(String id){
        Ticket result= ticketRepository.findById(id).get();
        result.setStatus(TicketStatus.CLOSED);
        return result.getStatus().toString();
    }
}
