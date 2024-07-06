package Com.Arvian.server.controllers;

import java.sql.SQLException;
import java.util.ArrayList;
import Com.Arvian.server.data_access.*;
import Com.Arvian.server.models.*;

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

    public String createPost(String ownerId, String text, int likes, int reposts, int replies, String postPicLoc) throws SQLException {
        Post post = new Post();
        post.setOwnerId(ownerId);
        post.setText(text);
        post.setLikesCount(likes);
        post.setCommentsCount(replies);
        post.setSharesCount(reposts);
        post.setPostPicLoc(postPicLoc);
        postDAO.savePost(post);
        return post.getPostId();
    }

    public String createPost(Post post) {
        try {
            postDAO.savePost(post);
            return "Post created with id: " + post.getPostId();
        } catch (SQLException e) {
            e.printStackTrace();
            return "SQLException occurred: " + e.getMessage();
        }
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

    public String getPosts() throws SQLException {
        ArrayList<Post> posts = postDAO.getPosts();
        if (posts == null) return null;
        return listToJson(posts);
    }

    public String getPostsByOwnerId(String ownerId) throws SQLException {
        ArrayList<Post> posts = postDAO.getPosts(ownerId);
        if (posts == null) return null;
        return listToJson(posts);
    }

    public String getPost(String id) throws SQLException {
        Post post = postDAO.getPost(id);
        if (post == null) return null;
        return postToJson(post);
    }

    public String getTimeline(String username) throws SQLException {
        ArrayList<Post> posts = postDAO.getPosts();
        ArrayList<Follow> followings = followDAO.getFollowings(username);
        ArrayList<Post> timelinePosts = new ArrayList<>();
        for (Post post : posts) {
            if (isFollowingPost(post.getOwnerId(), followings)) {
                timelinePosts.add(post);
            }
        }
        return listToJson(timelinePosts);
    }

    private boolean isFollowingPost(String postOwnerId, ArrayList<Follow> followings) throws SQLException {
        for (Follow follow : followings) {
            if (follow.getFollowed().equals(postOwnerId)) {
                return true;
            }
        }
        return false;
    }

    private String postToJson(Post post) {
        return "{"
                + "\"postId\":\"" + post.getPostId() + "\","
                + "\"ownerId\":\"" + post.getOwnerId() + "\","
                + "\"text\":\"" + post.getText() + "\","
                + "\"likesCount\":" + post.getLikesCount() + ","
                + "\"commentsCount\":" + post.getCommentsCount() + ","
                + "\"sharesCount\":" + post.getSharesCount() + ","
                + "\"viewsCount\":" + post.getViewsCount() + ","
                + "\"postPicLoc\":\"" + post.getPostPicLoc() + "\","
                + "\"createdAt\":\"" + post.getCreatedAt() + "\""
                + "}";
    }

    private <T> String listToJson(ArrayList<T> list) {
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            T item = list.get(i);
            if (i > 0) json.append(",");
            if (item instanceof Post) {
                json.append(postToJson((Post) item));
            }
        }
        json.append("]");
        return json.toString();
    }
}
