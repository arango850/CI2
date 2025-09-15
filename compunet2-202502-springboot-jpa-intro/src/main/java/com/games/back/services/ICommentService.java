package com.games.back.services;

import java.sql.Timestamp;
import java.util.List;

import com.games.back.model.Comment;
import com.games.back.model.User;

public interface ICommentService {
    List<Comment> findByUser(User user);
    List<Comment> findByGameIdAndCreatedAtAfter(Long gameId, Timestamp date);

}
