package Com.Arvian.server.data_access;

import Com.Arvian.server.models.Post;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;

public class PostDAO {

    private final Connection connection;
    public PostDAO() throws SQLException {
        connection = DBHandler.getConnection();
        createPostTable();
    }

    public void createPostTable() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS posts (post_id SERIAL PRIMARY KEY, owner_id VARCHAR(36) NOT NULL, text VARCHAR(300) NOT NULL, likes_count INT DEFAULT 0, comments_count INT DEFAULT 0, shares_count INT DEFAULT 0, views_count INT DEFAULT 0, created_at TIMESTAMP DEFAULT now())");
        statement.executeUpdate();
    }

    public void savePost(Post post) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("INSERT INTO posts (post_id, owner_id, text, likes_count, comments_count, shares_count, views_count) VALUES (?, ?, ?, ?, ?, ?, ?)");
        statement.setString(1, post.getPostId());
        statement.setString(2, post.getOwnerId());
        statement.setString(3, post.getText());
        statement.setInt(4, post.getLikesCount());
        statement.setInt(5, post.getCommentsCount());
        statement.setInt(6, post.getSharesCount());
        statement.setInt(7, post.getViewsCount());
        statement.executeUpdate();
    }

    public void updatePost(Post post) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("UPDATE posts SET owner_id = ?, text = ?, likes_count = ?, comments_count = ?, shares_count = ?, views_count = ? WHERE post_id = ?");
        statement.setString(1, post.getOwnerId());
        statement.setString(2, post.getText());
        statement.setInt(3, post.getLikesCount());
        statement.setInt(4, post.getCommentsCount());
        statement.setInt(5, post.getSharesCount());
        statement.setInt(6, post.getViewsCount());
        statement.setString(7, post.getPostId());
        statement.executeUpdate();
    }

    public void deletePost(Post post) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("DELETE FROM posts WHERE post_id = ?");
        statement.setString(1, post.getPostId());
        statement.executeUpdate();
    }
    public void deletePost(String postId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("DELETE FROM posts WHERE post_id = ?");
        statement.setString(1, postId);
        statement.executeUpdate();
    }
    public void deletePosts() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("DELETE FROM posts");
        statement.executeUpdate();
    }
    public Post getPost(String postId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM posts WHERE post_id = ?");
        statement.setString(1, postId);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            String ownerId = resultSet.getString("owner_id");
            String text = resultSet.getString("text");
            int likesCount = resultSet.getInt("likes_count");
            int commentsCount = resultSet.getInt("comments_count");
            int sharesCount = resultSet.getInt("shares_count");
            int viewsCount = resultSet.getInt("views_count");
            Timestamp timestamp = resultSet.getTimestamp("created_at");
            Date createdAt = new Date(timestamp.getTime());
            String postPicLoc = resultSet.getString("postPicLoc");
            return new Post(postId, ownerId, text, likesCount, commentsCount, sharesCount, viewsCount, createdAt, postPicLoc);
        }
        return null;
    }

    public ArrayList<Post> getPosts() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM posts");
        ResultSet resultSet = statement.executeQuery();
        ArrayList<Post> posts = new ArrayList<>();
        while (resultSet.next()) {
            String postId = resultSet.getString("post_id");
            String ownerId = resultSet.getString("owner_id");
            String text = resultSet.getString("text");
            int likesCount = resultSet.getInt("likes_count");
            int commentsCount = resultSet.getInt("comments_count");
            int sharesCount = resultSet.getInt("shares_count");
            int viewsCount = resultSet.getInt("views_count");
            Timestamp timestamp = resultSet.getTimestamp("created_at");
            Date createdAt = new Date(timestamp.getTime());
            String postPicLoc = resultSet.getString("postPicLoc");

            posts.add(new Post(postId, ownerId, text, likesCount, commentsCount, sharesCount, viewsCount, createdAt, postPicLoc));
        }
        return posts;
    }

    public ArrayList<Post> getPosts(String ownerId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM posts WHERE owner_id = ?");
        statement.setString(1, ownerId);
        ResultSet resultSet = statement.executeQuery();
        ArrayList<Post> posts = new ArrayList<>();
        while (resultSet.next()) {
            String postId = resultSet.getString("post_id");
            String text = resultSet.getString("text");
            int likesCount = resultSet.getInt("likes_count");
            int commentsCount = resultSet.getInt("comments_count");
            int sharesCount = resultSet.getInt("shares_count");
            int viewsCount = resultSet.getInt("views_count");
            Timestamp timestamp = resultSet.getTimestamp("created_at");
            Date createdAt = new Date(timestamp.getTime());
            String postPicLoc = resultSet.getString("postPicLoc");

            posts.add(new Post(postId, ownerId, text, likesCount, commentsCount, sharesCount, viewsCount, createdAt, postPicLoc));
        }
        return posts;
    }
}