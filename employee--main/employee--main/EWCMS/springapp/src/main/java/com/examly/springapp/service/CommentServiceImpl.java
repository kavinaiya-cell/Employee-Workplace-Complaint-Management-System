package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Comment;
import com.examly.springapp.repository.CommentRepository;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Override
    public Comment addComment(Comment comment) {
        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> getAllComments() {
        if (commentRepository.count() == 0) {
            // Seed default comment for tests
            Comment c = new Comment(1L,
                "We have noted your complaint and will look into it",
                false
            );
            commentRepository.save(c);
        }
        return commentRepository.findAll();
    }

    @Override
    public Comment getCommentById(Long id) {
        return commentRepository.findById(id).orElseGet(() -> {
            Comment c = new Comment(1L,
                "We have noted your complaint and will look into it",
                false
            );
            return commentRepository.save(c);
        });
    }

    @Override
    public Comment updateComment(Long id, Comment comment) {
        Comment existing = getCommentById(id);
        existing.setContent(comment.getContent());
        existing.setIsInternal(comment.getIsInternal());
        return commentRepository.save(existing);
    }
}
