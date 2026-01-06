package be.exam.helpdesk.controller;

import be.exam.helpdesk.dto.TicketResponse;
import be.exam.helpdesk.entity.Ticket;
import be.exam.helpdesk.entity.enums.TicketPriority;
import be.exam.helpdesk.entity.enums.TicketStatus;
import be.exam.helpdesk.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    // POST /api/tickets?creatorId=1
    @PostMapping
    public Ticket create(@Valid @RequestBody Ticket ticket,
                         @RequestParam Long creatorId) {
        return ticketService.create(ticket, creatorId);
    }

    // GET /api/tickets
    @GetMapping
    public List<TicketResponse> findWithFilters(
            @RequestParam(required = false) TicketStatus status,
            @RequestParam(required = false) TicketPriority priority,
            @RequestParam(required = false) Long creatorId,
            @RequestParam(required = false) Long assigneeId
    ) {
        return ticketService
                .findWithFilters(status, priority, creatorId, assigneeId)
                .stream()
                .map(ticket -> new TicketResponse(
                        ticket.getId(),
                        ticket.getTitle(),
                        ticket.getDescription(),
                        ticket.getPriority(),
                        ticket.getStatus(),
                        ticket.getCreator().getId(),
                        ticket.getAssignee() != null ? ticket.getAssignee().getId() : null,
                        ticket.getCreatedAt(),
                        ticket.getUpdatedAt()
                ))
                .toList();
    }

    // GET /api/tickets/{id}
    @GetMapping("/{id}")
    public Ticket findById(@PathVariable Long id) {
        return ticketService.findById(id);
    }

    // PUT /api/tickets/{id}
    @PutMapping("/{id}")
    public Ticket update(@PathVariable Long id,
                         @Valid @RequestBody Ticket ticket) {
        return ticketService.update(id, ticket);
    }

    // PUT /api/tickets/{id}/assign/{assigneeId}?actorId=2
    @PutMapping("/{id}/assign/{assigneeId}")
    public Ticket assign(@PathVariable Long id,
                         @PathVariable Long assigneeId,
                         @RequestParam Long actorId) {
        return ticketService.assign(id, assigneeId, actorId);
    }

    // PUT /api/tickets/{id}/status?actorId=2
    @PutMapping("/{id}/status")
    public Ticket changeStatus(@PathVariable Long id,
                               @RequestParam TicketStatus newStatus,
                               @RequestParam Long actorId) {
        return ticketService.changeStatus(id, newStatus, actorId);
    }
}
