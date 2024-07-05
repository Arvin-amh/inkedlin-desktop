package Com.Arvian.server.controllers;


import Com.Arvian.server.data_access.CommentDAO;
import Com.Arvian.server.models.Comment;
import Com.Arvian.server.models.Like;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.sql.SQLException;
import java.util.ArrayList;

public class CommentController {
    private final CommentDAO commentDAO;

    public CommentController() throws SQLException {
        commentDAO = new CommentDAO();
    }
    public void createComment(String commentId, String userId, String postId, String text) throws SQLException {
        commentDAO.saveComment(new Comment(commentId, userId, postId, text));
    }
    public void deleteComment(String commentId) throws SQLException {
        commentDAO.deleteComment(commentId);
    }
    public String getComment(String commentId) throws SQLException, JsonProcessingException {
        Comment c = commentDAO.getComment(commentId);
        if (c == null) return null;
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(c);
    }
    public String getCommentsByPostId(String postId) throws SQLException, JsonProcessingException {
        ArrayList<Comment> coms = commentDAO.getCommentsByPostId(postId);
        if(coms == null) return null;
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(coms);
    }


    public String getCommentsByUserId(String userId) throws SQLException, JsonProcessingException  {
        ArrayList<Comment> coms = commentDAO.getCommentsByUserId(userId);
        if(coms == null) return null;
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(coms);
    }

    public String getComments() throws SQLException, JsonProcessingException {
        ArrayList<Comment> coms = commentDAO.getComments();
        if (coms == null) return null;
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(coms);
    }

    public void deleteComments() throws SQLException {
        commentDAO.deleteComments();
    }
}
