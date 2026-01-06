package be.exam.helpdesk.repository;

import be.exam.helpdesk.entity.Ticket;
import be.exam.helpdesk.entity.enums.TicketPriority;
import be.exam.helpdesk.entity.enums.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByStatus(TicketStatus status);

    List<Ticket> findByPriority(TicketPriority priority);

    List<Ticket> findByCreatorId(Long creatorId);

    List<Ticket> findByAssigneeId(Long assigneeId);

    List<Ticket> findByStatusAndPriority(TicketStatus status, TicketPriority priority);
}
