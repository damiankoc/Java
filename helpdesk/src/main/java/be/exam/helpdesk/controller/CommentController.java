package be.exam.helpdesk.controller;

import be.exam.helpdesk.entity.Comment;
import be.exam.helpdesk.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets/{ticketId}/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    // POST /api/tickets/{ticketId}/comments?authorId=1
    @PostMapping
    public Comment create(@PathVariable Long ticketId,
                          @RequestParam Long authorId,
                          @Valid @RequestBody Comment comment) {
        return commentService.create(ticketId, comment, authorId);
    }

    // GET /api/tickets/{ticketId}/comments
    @GetMapping
    public List<Comment> findByTicket(@PathVariable Long ticketId) {
        return commentService.findByTicket(ticketId);
    }
}
