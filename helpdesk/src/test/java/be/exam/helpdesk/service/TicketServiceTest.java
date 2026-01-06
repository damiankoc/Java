package be.exam.helpdesk.service;

import be.exam.helpdesk.entity.Ticket;
import be.exam.helpdesk.entity.User;
import be.exam.helpdesk.entity.enums.UserRole;
import be.exam.helpdesk.repository.TicketRepository;
import be.exam.helpdesk.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TicketServiceTest {

    @InjectMocks
    private TicketService ticketService;

    @Mock
    private TicketRepository ticketRepository;

    @Mock
    private UserRepository userRepository;

    @Test
    void agentCanAssignTicket() {
        // GIVEN
        User agent = new User();
        agent.setId(1L);
        agent.setRole(UserRole.AGENT);

        User assignee = new User();
        assignee.setId(2L);

        Ticket ticket = new Ticket();
        ticket.setId(10L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(agent));
        when(userRepository.findById(2L)).thenReturn(Optional.of(assignee));
        when(ticketRepository.findById(10L)).thenReturn(Optional.of(ticket));

        // WHEN
        ticketService.assign(10L, 2L, 1L);

        // THEN
        verify(ticketRepository).save(ticket);
    }
}
