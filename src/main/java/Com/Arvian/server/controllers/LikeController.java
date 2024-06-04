package Com.Arvian.server.controllers;

import Com.Arvian.server.data_access.LikeDAO;
import Com.Arvian.server.models.Like;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.sql.SQLException;
import java.util.ArrayList;

public class LikeController {
    private final LikeDAO likeDAO;

    public LikeController() throws SQLException {
        likeDAO = new LikeDAO();
    }

    public void createLike(String userId, String postId) throws SQLException {
        likeDAO.saveLike(userId, postId);
    }

    public void deleteLike(String userId, String postId) throws SQLException {
        likeDAO.deleteLike(userId, postId);
    }

    public void deleteLikes() throws SQLException {
        likeDAO.deleteLikes();
    }

    public void deleteLikesByPostId(String postId) throws SQLException {
        likeDAO.deleteLikesByPostId(postId);
    }

    public void deleteLikesByUserId(String userId) throws SQLException {
        likeDAO.deleteLikesByUserId(userId);
    }

    public int getLikesCount(String postId) throws SQLException {
        return likeDAO.getLikesCount(postId);
    }

    public String getLikes() throws SQLException, JsonProcessingException {
        ArrayList<Like> likes = likeDAO.getLikes();
        if (likes == null) return null;
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(likes);
    }

    public String getLikesByPostId(String postId) throws SQLException, JsonProcessingException {
        ArrayList<Like> likes = likeDAO.getLikesByPostId(postId);
        if (likes == null) return null;
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(likes);
    }

    public String getLikesByUserId(String userId) throws SQLException, JsonProcessingException {
        ArrayList<Like> likes = likeDAO.getLikesByUserId(userId);
        if (likes == null) return null;
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(likes);
    }

    public boolean isLiked(String userId, String postId) throws SQLException {
        return likeDAO.isLiked(userId, postId);
    }
}

