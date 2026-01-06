package be.exam.helpdesk.service;

import be.exam.helpdesk.entity.Ticket;
import be.exam.helpdesk.entity.User;
import be.exam.helpdesk.entity.enums.TicketPriority;
import be.exam.helpdesk.entity.enums.TicketStatus;
import be.exam.helpdesk.entity.enums.UserRole;
import be.exam.helpdesk.exception.BadRequestException;
import be.exam.helpdesk.exception.ForbiddenException;
import be.exam.helpdesk.exception.NotFoundException;
import be.exam.helpdesk.repository.TicketRepository;
import be.exam.helpdesk.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public Ticket create(Ticket ticket, Long creatorId) {
        User creator = userRepository.findById(creatorId)
                .orElseThrow(() -> new NotFoundException("Creator not found"));

        ticket.setCreator(creator);
        ticket.setStatus(TicketStatus.OPEN);
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setUpdatedAt(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    public Ticket update(Long ticketId, Ticket updatedTicket) {
        Ticket ticket = findById(ticketId);

        if (ticket.getStatus() == TicketStatus.CLOSED) {
            throw new BadRequestException("Closed ticket cannot be modified");
        }

        ticket.setTitle(updatedTicket.getTitle());
        ticket.setDescription(updatedTicket.getDescription());
        ticket.setPriority(updatedTicket.getPriority());
        ticket.setUpdatedAt(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    public Ticket assign(Long ticketId, Long assigneeId, Long actorId) {
        User actor = userRepository.findById(actorId)
                .orElseThrow(() -> new NotFoundException("Actor not found"));

        if (actor.getRole() != UserRole.AGENT) {
            throw new ForbiddenException("Only AGENT can assign tickets");
        }

        Ticket ticket = findById(ticketId);
        User assignee = userRepository.findById(assigneeId)
                .orElseThrow(() -> new NotFoundException("Assignee not found"));

        ticket.setAssignee(assignee);
        ticket.setUpdatedAt(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    public Ticket changeStatus(Long ticketId, TicketStatus newStatus, Long actorId) {
        User actor = userRepository.findById(actorId)
                .orElseThrow(() -> new NotFoundException("Actor not found"));

        if (actor.getRole() != UserRole.AGENT) {
            throw new ForbiddenException("Only AGENT can change ticket status");
        }

        Ticket ticket = findById(ticketId);
        ticket.setStatus(newStatus);
        ticket.setUpdatedAt(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    public Ticket findById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ticket not found"));
    }

    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    public List<Ticket> findWithFilters(
        TicketStatus status,
        TicketPriority priority,
        Long creatorId,
        Long assigneeId
    ) {

        // Aucun filtre → tout
        if (status == null && priority == null && creatorId == null && assigneeId == null) {
            return ticketRepository.findAll();
        }

        // Cas simples (les plus fréquents)
        if (status != null && priority != null) {
            return ticketRepository.findByStatusAndPriority(status, priority);
        }

        if (status != null) {
            return ticketRepository.findByStatus(status);
        }

        if (priority != null) {
            return ticketRepository.findByPriority(priority);
        }

        if (creatorId != null) {
            return ticketRepository.findByCreatorId(creatorId);
        }

        if (assigneeId != null) {
            return ticketRepository.findByAssigneeId(assigneeId);
        }

        // fallback (sécurité)
        return ticketRepository.findAll();
    }

    
}
