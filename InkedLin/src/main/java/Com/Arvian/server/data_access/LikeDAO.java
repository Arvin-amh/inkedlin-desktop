package Com.Arvian.server.data_access;
import Com.Arvian.server.models.Like;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

public class LikeDAO {
    private final Connection connection;

    public LikeDAO() throws SQLException {
        connection = DBHandler.getConnection();
        createLikeTable();
    }

    private void createLikeTable() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS likes (like_id SERIAL PRIMARY KEY, user_id VARCHAR(36), post_id VARCHAR(36), created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
        statement.executeUpdate();
    }

    public void saveLike(String userId, String postId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("INSERT INTO likes (user_id, post_id) VALUES (?, ?)");
        statement.setString(1, userId);
        statement.setString(2, postId);

        statement.executeUpdate();
    }

    public void deleteLike(String userId, String postId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("DELETE FROM likes WHERE user_id = ? AND post_id = ?");
        statement.setString(1, userId);
        statement.setString(2, postId);

        statement.executeUpdate();
    }

    public void deleteLikes() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("DELETE * FROM likes");
        statement.executeUpdate();
    }

    public void deleteLikesByPostId(String postId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("DELETE FROM likes WHERE post_id = ?");
        statement.setString(1, postId);
        statement.executeUpdate();
    }

    public void deleteLikesByUserId(String userId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("DELETE FROM likes WHERE user_id = ?");
        statement.setString(1, userId);
        statement.executeUpdate();
    }

    public int getLikesCount(String postId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT COUNT(*) FROM likes WHERE post_id = ?");
        statement.setString(1, postId);

        return statement.executeQuery().getInt(1);
    }

    public ArrayList<Like> getLikesByPostId(String postId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM likes WHERE post_id = ?");
        statement.setString(1, postId);
        ArrayList<Like> likes = new ArrayList<>();
        var resultSet = statement.executeQuery();
        while (resultSet.next()) {
            likes.add(new Like(resultSet.getString("like_id") ,resultSet.getString("user_id"), resultSet.getString("post_id"), resultSet.getTimestamp("created_at")));
        }

        return likes;
    }

    public ArrayList<Like> getLikesByUserId(String userId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM likes WHERE user_id = ?");
        statement.setString(1, userId);
        ArrayList<Like> likes = new ArrayList<>();
        var resultSet = statement.executeQuery();
        while (resultSet.next()) {
            likes.add(new Like(resultSet.getString("like_id") ,resultSet.getString("user_id"), resultSet.getString("post_id"), resultSet.getTimestamp("created_at")));
        }

        return likes;
    }

    public ArrayList<Like> getLikes() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM likes");
        ArrayList<Like> likes = new ArrayList<>();
        var resultSet = statement.executeQuery();
        while (resultSet.next()) {
            likes.add(new Like(resultSet.getString("like_id") ,resultSet.getString("user_id"), resultSet.getString("post_id"), resultSet.getTimestamp("created_at")));
        }

        return likes;
    }

    public boolean isLiked(String userId, String postId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM likes WHERE user_id = ? AND post_id = ?");
        statement.setString(1, userId);
        statement.setString(2, postId);

        return statement.executeQuery().next();
    }
}

