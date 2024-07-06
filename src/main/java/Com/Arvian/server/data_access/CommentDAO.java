package Com.Arvian.server.data_access;

import Com.Arvian.server.models.Comment;
import Com.Arvian.server.models.Like;

import java.sql.*;
import java.util.ArrayList;

public class CommentDAO {
    private Connection connection;

    public CommentDAO() throws SQLException {
        connection = DBHandler.getConnection();
        createCommentTable();
    }
    public void createCommentTable() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS comments (commentId VARCHAR(36) PRIMARY KEY, commentUserId VARCHAR(36), commentPostId VARCHAR(36), commentContent VARCHAR(400))");
        statement.executeUpdate();
    }
    public void saveComment(Comment comment) throws SQLException {
        String sql = "INSERT INTO comments (commentId, commentUserId, commentPostId, commentContent) VALUES (?, ?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, comment.getCommentId());
        statement.setString(2, comment.getCommentUserId());
        statement.setString(3, comment.getCommentPostId());
        statement.setString(4, comment.getCommentContent());
        statement.executeUpdate();
    }

    public void updateComment(Comment comment) throws SQLException {
        String sql = "UPDATE comments SET commentUserId = ?, commentPostId = ?, commentContent = ? WHERE commentId = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, comment.getCommentUserId());
        statement.setString(2, comment.getCommentPostId());
        statement.setString(3, comment.getCommentContent());
        statement.setString(4, comment.getCommentId());
        statement.executeUpdate();
    }

    public void deleteComment(String commentId) throws SQLException {
        String sql = "DELETE FROM comments WHERE commentId = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, commentId);
        statement.executeUpdate();
    }

    public Comment getComment(String commentId) throws SQLException {
        String sql = "SELECT * FROM comments WHERE commentId = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, commentId);
        ResultSet resultSet = statement.executeQuery();

        if (resultSet.next()) {
            Comment comment = new Comment();
            comment.setCommentId(resultSet.getString("commentId"));
            comment.setCommentUserId(resultSet.getString("commentUserId"));
            comment.setCommentPostId(resultSet.getString("commentPostId"));
            comment.setCommentContent(resultSet.getString("commentContent"));
            return comment;
        }

        return null;
    }
    public ArrayList<Comment> getCommentsByPostId(String postId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM comments WHERE post_id = ?");
        statement.setString(1, postId);
        ArrayList<Comment> coms = new ArrayList<>();
        var resultSet = statement.executeQuery();
        while (resultSet.next()) {
            coms.add(new Comment(resultSet.getString("commentId") ,resultSet.getString("commentUserId"), resultSet.getString("commentPostId"), resultSet.getString("commentContent")));
        }

        return coms;
    }

    public ArrayList<Comment> getComments() throws SQLException {
        String sql = "SELECT * FROM comments";
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery();

        ArrayList<Comment> comments = new ArrayList<>();
        while (resultSet.next()) {
            Comment comment = new Comment();
            comment.setCommentId(resultSet.getString("commentId"));
            comment.setCommentUserId(resultSet.getString("commentUserId"));
            comment.setCommentPostId(resultSet.getString("commentPostId"));
            comment.setCommentContent(resultSet.getString("commentContent"));
            comments.add(comment);
        }

        return comments;
    }

    public ArrayList<Comment> getCommentsByUserId(String userId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM comments WHERE commentUserId = ?");
        statement.setString(1, userId);
        ArrayList<Comment> coms = new ArrayList<>();
        var resultSet = statement.executeQuery();
        while (resultSet.next()) {
            coms.add(new Comment(resultSet.getString("commentId") ,resultSet.getString("commentUserId"), resultSet.getString("commentPostId"), resultSet.getString("commentContent")));
        }

        return coms;
    }

    public void deleteComments() throws SQLException{
        PreparedStatement statement = connection.prepareStatement("DELETE * FROM comments");
        statement.executeUpdate();
    }
}