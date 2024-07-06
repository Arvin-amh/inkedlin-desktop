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
        PreparedStatement statement = connection.prepareStatement(
                "CREATE TABLE IF NOT EXISTS posts (" +
                        "post_id SERIAL PRIMARY KEY, " +
                        "owner_id VARCHAR(36) NOT NULL, " +
                        "text VARCHAR(300) NOT NULL, " +
                        "likes_count INT DEFAULT 0, " +
                        "comments_count INT DEFAULT 0, " +
                        "shares_count INT DEFAULT 0, " +
                        "views_count INT DEFAULT 0, " +
                        "created_at TIMESTAMP DEFAULT now(), " +
                        "post_pic_loc VARCHAR(255) DEFAULT NULL)"); // Updated column name
        statement.executeUpdate();
    }

    public void savePost(Post post) throws SQLException {
        String[] returnId = { "post_id" }; // Specify the column that contains the generated key
        PreparedStatement statement = connection.prepareStatement(
                "INSERT INTO posts (owner_id, text, likes_count, comments_count, shares_count, views_count, post_pic_loc) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)", returnId); // Include the returnId in the prepare statement
        statement.setString(1, post.getOwnerId());
        statement.setString(2, post.getText());
        statement.setInt(3, post.getLikesCount());
        statement.setInt(4, post.getCommentsCount());
        statement.setInt(5, post.getSharesCount());
        statement.setInt(6, post.getViewsCount());
        statement.setString(7, post.getPostPicLoc());

        int affectedRows = statement.executeUpdate();

        if (affectedRows > 0) {
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    post.setPostId(generatedKeys.getString(1)); // Set the generated ID to the post object
                } else {
                    throw new SQLException("Creating post failed, no ID obtained.");
                }
            }
        } else {
            throw new SQLException("Creating post failed, no rows affected.");
        }
    }


    public void updatePost(Post post) throws SQLException {
        PreparedStatement statement = connection.prepareStatement(
                "UPDATE posts SET owner_id = ?, text = ?, likes_count = ?, comments_count = ?, shares_count = ?, views_count = ?, post_pic_loc = ? " +
                        "WHERE post_id = ?"); // Updated column name
        statement.setString(1, post.getOwnerId());
        statement.setString(2, post.getText());
        statement.setInt(3, post.getLikesCount());
        statement.setInt(4, post.getCommentsCount());
        statement.setInt(5, post.getSharesCount());
        statement.setInt(6, post.getViewsCount());
        statement.setString(7, post.getPostPicLoc());
        statement.setString(8, post.getPostId());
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
            Post post = new Post();
            post.setPostId(resultSet.getString("post_id"));
            post.setOwnerId(resultSet.getString("owner_id"));
            post.setText(resultSet.getString("text"));
            post.setLikesCount(resultSet.getInt("likes_count"));
            post.setCommentsCount(resultSet.getInt("comments_count"));
            post.setSharesCount(resultSet.getInt("shares_count"));
            post.setViewsCount(resultSet.getInt("views_count"));
            post.setCreatedAt(resultSet.getTimestamp("created_at"));
            post.setPostPicLoc(resultSet.getString("post_pic_loc")); // Updated column name
            return post;
        } else {
            return null;
        }
    }


    public ArrayList<Post> getPosts() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM posts");
        ResultSet resultSet = statement.executeQuery();
        ArrayList<Post> posts = new ArrayList<>();

        while (resultSet.next()) {
            Post post = new Post();
            post.setPostId(resultSet.getString("post_id"));
            post.setOwnerId(resultSet.getString("owner_id"));
            post.setText(resultSet.getString("text"));
            post.setLikesCount(resultSet.getInt("likes_count"));
            post.setCommentsCount(resultSet.getInt("comments_count"));
            post.setSharesCount(resultSet.getInt("shares_count"));
            post.setViewsCount(resultSet.getInt("views_count"));
            post.setCreatedAt(resultSet.getTimestamp("created_at"));
            post.setPostPicLoc(resultSet.getString("post_pic_loc")); // Updated column name
            posts.add(post);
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
            String postpicloc = resultSet.getString("post_pic_loc");

            posts.add(new Post(postId, ownerId, text, likesCount, commentsCount, sharesCount, viewsCount, createdAt, postpicloc));
        }
        return posts;
    }
}