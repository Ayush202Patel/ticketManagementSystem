package bms.fresher.project.ticket.dto.request;

import bms.fresher.project.ticket.enums.TicketPriority;

public record TicketRequest (
    String title,
    String description,
    String CreatedBy,
    TicketPriority priority
){};