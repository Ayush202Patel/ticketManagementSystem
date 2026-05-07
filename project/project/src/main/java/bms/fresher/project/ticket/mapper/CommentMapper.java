package bms.fresher.project.ticket.mapper;

import bms.fresher.project.ticket.dto.request.CommentRequest;
import bms.fresher.project.ticket.dto.response.CommentResponse;
import bms.fresher.project.ticket.entity.Comment;

public class CommentMapper {
    Comment toEntity(String ticketId,CommentRequest commentRequest) {
        Comment comment = new Comment();
        comment.setTicketId(ticketId);
        comment.setComment(commentRequest.message());
        comment.setCommentedBy(commentRequest.commentedBy());
        return comment;
    }
    CommentResponse toResponse(Comment comment) {
        return new CommentResponse(
                comment.getId(),
                comment.getTicketId(),
                comment.getComment(),
                comment.getCommentedBy(),
                comment.getCommentedAt()
        );
    }
}
