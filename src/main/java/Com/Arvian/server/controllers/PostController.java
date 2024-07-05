package Com.Arvian.server.controllers;

import java.sql.SQLException;
import java.util.ArrayList;
import Com.Arvian.server.data_access.*;
import Com.Arvian.server.models.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class PostController {
    private final PostDAO postDAO;

    private final FollowDAO followDAO;
    public PostController() throws SQLException {
        postDAO = new PostDAO();
        followDAO = new FollowDAO();
    }

    public void createPost(String ownerId, String text) throws SQLException {
        Post post = new Post();
        post.setOwnerId(ownerId);
        post.setText(text);
        postDAO.savePost(post);
    }
    public String createPost( String ownerId, String text, int likes, int reposts, int replies , String postPicLoc) throws SQLException {
        Post post = new Post();
        post.setOwnerId(ownerId);
        post.setText(text);
        post.setLikesCount(likes);
        post.setCommentsCount(replies);
        post.setSharesCount(reposts);
        post.setPosPicLoc(postPicLoc);
        postDAO.savePost(post);
        return post.getPostId();
    }

    public void updatePost(String ownerId, String text, int likesCount, int commentsCount, int sharesCount, int viewsCount) throws SQLException {
        Post post = new Post();
        post.setOwnerId(ownerId);
        post.setText(text);
        post.setLikesCount(likesCount);
        post.setCommentsCount(commentsCount);
        post.setSharesCount(sharesCount);
        post.setViewsCount(viewsCount);
        postDAO.updatePost(post);
    }

    public void deletePost(String id) throws SQLException {
        postDAO.deletePost(id);
    }
    public void deletePosts() throws SQLException {
        postDAO.deletePosts();
    }

    public String getPosts() throws SQLException, JsonProcessingException {
        ArrayList<Post> posts =  postDAO.getPosts();
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(posts);
    }

    public String getPostsByOwnerId(String ownerId) throws SQLException, JsonProcessingException {
        ArrayList<Post> posts =  postDAO.getPosts(ownerId);
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(posts);
    }

    public String getPost(String id) throws SQLException, JsonProcessingException {
        Post post = postDAO.getPost(id);
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(post);
    }

    public String getTimeline(String username) throws SQLException, JsonProcessingException {
        ArrayList<Post> posts = postDAO.getPosts();
        ArrayList<Follow> followings = followDAO.getFollowings(username);
        ArrayList<Post> timelinePosts = new ArrayList<>();
        for (Post post : posts) {
            if (isFollowingPost(post.getOwnerId(), followings)) {
                timelinePosts.add(post);
            }
        }
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(timelinePosts);
    }

    private boolean isFollowingPost(String postOwnerId, ArrayList<Follow> followings) throws SQLException {
        for (Follow follow : followings) {
            if (follow.getFollowed().equals(postOwnerId)) {
                return true;
            }
        }
        return false;
    }

}