package com.games.back.services.impl;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import com.games.back.model.Comment;
import com.games.back.model.User;
import com.games.back.repository.ICommentRepository;
import com.games.back.services.ICommentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements ICommentService{

    private final ICommentRepository commentRepository;
    private final Logger logger = Logger.getLogger(CommentServiceImpl.class.getName());
    @Override
    public List<Comment> findByUser(User user) {
        logger.info("Finding comments by user: " + user.getId());
        return commentRepository.findByUser(user);
    }


}
