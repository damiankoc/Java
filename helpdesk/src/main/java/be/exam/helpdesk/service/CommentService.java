package be.exam.helpdesk.service;

import be.exam.helpdesk.entity.Comment;
import be.exam.helpdesk.entity.Ticket;
import be.exam.helpdesk.entity.User;
import be.exam.helpdesk.exception.NotFoundException;
import be.exam.helpdesk.repository.CommentRepository;
import be.exam.helpdesk.repository.TicketRepository;
import be.exam.helpdesk.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public Comment create(Long ticketId, Comment comment, Long authorId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new NotFoundException("Ticket not found"));

        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new NotFoundException("Author not found"));

        comment.setTicket(ticket);
        comment.setAuthor(author);
        comment.setCreatedAt(LocalDateTime.now());

        return commentRepository.save(comment);
    }

    public List<Comment> findByTicket(Long ticketId) {
        return commentRepository.findByTicketId(ticketId);
    }
}
