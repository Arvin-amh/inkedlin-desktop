package Com.Arvian.server.data_access;

import Com.Arvian.server.models.User;

import java.sql.*;
import java.util.ArrayList;

public class UserDAO {
    private final Connection connection;
    public UserDAO() throws SQLException {
        connection = DBHandler.getConnection();
        createUserTable();
    }

    public void createUserTable() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS users (id VARCHAR(36) PRIMARY KEY, first_name VARCHAR(255), last_name VARCHAR(255), password VARCHAR(255), country VARCHAR(255), additional_name VARCHAR(255), pic_loc VARCHAR(255), profession VARCHAR(255), city VARCHAR(255), header VARCHAR(255))");
        statement.executeUpdate();
    }

    public void saveUser(User user) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("INSERT INTO users (id, first_name, last_name, password, country, additional_name, pic_loc, profession, city, header) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        statement.setString(1, user.getId());
        statement.setString(2, user.getFirstName());
        statement.setString(3, user.getLastName());
        statement.setString(4, user.getPass());
        statement.setString(5, user.getCountry());
        statement.setString(6, user.getAdditionalName());
        statement.setString(7, user.getPicLoc());
        statement.setString(8, user.getProfession());
        statement.setString(9, user.getCity());
        statement.setString(10, user.getHeader());
        statement.executeUpdate();
    }

    public void deleteUser(User user) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("DELETE FROM users WHERE id = ?");
        statement.setString(1, user.getId());
        statement.executeUpdate();
    }

    public void deleteUsers() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("DELETE FROM users");
        statement.executeUpdate();
    }

    public void updateUser(User user) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("UPDATE users SET first_name = ?, last_name = ?, password = ?, country = ?, additional_name = ?, pic_loc = ?, profession = ?, city = ?, header = ? WHERE id = ?");
        statement.setString(1, user.getFirstName());
        statement.setString(2, user.getLastName());
        statement.setString(3, user.getPass());
        statement.setString(4, user.getCountry());
        statement.setString(5, user.getAdditionalName());
        statement.setString(6, user.getPicLoc());
        statement.setString(7, user.getProfession());
        statement.setString(8, user.getCity());
        statement.setString(9, user.getHeader());
        statement.setString(10, user.getId());
        statement.executeUpdate();
    }

    public User getUser(String userId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM users WHERE id = ?");
        statement.setString(1, userId);
        ResultSet resultSet = statement.executeQuery();

        if (resultSet.next()) {
            User user = new User();
            user.setId(resultSet.getString("id"));
            user.setFirstName(resultSet.getString("first_name"));
            user.setLastName(resultSet.getString("last_name"));
            user.setPass(resultSet.getString("password"));
            user.setCountry(resultSet.getString("country"));
            user.setAdditionalName(resultSet.getString("additional_name"));
            user.setPicLoc(resultSet.getString("pic_loc"));
            user.setProfession(resultSet.getString("profession"));
            user.setCity(resultSet.getString("city"));
            user.setHeader(resultSet.getString("header"));
            return user;
        }

        return null; // User not found
    }
    public User getUser(String email, String password) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM users WHERE email = ? AND password = ?");
        statement.setString(1, email);
        statement.setString(2, password);
        ResultSet resultSet = statement.executeQuery();

        if (resultSet.next()) {
            User user = new User();
            user.setId(resultSet.getString("id"));
            user.setFirstName(resultSet.getString("first_name"));
            user.setLastName(resultSet.getString("last_name"));
            user.setPass(resultSet.getString("password"));
            user.setCountry(resultSet.getString("country"));
            user.setAdditionalName(resultSet.getString("additional_name"));
            user.setPicLoc(resultSet.getString("pic_loc"));
            user.setProfession(resultSet.getString("profession"));
            user.setCity(resultSet.getString("city"));
            user.setHeader(resultSet.getString("header"));
            return user;
        }

        return null; // User not found
    }

    public ArrayList<User> getUsers() throws SQLException {
        ArrayList<User> users = new ArrayList<User>();
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM users");
        ResultSet resultSet = statement.executeQuery();
        while (resultSet.next()) {
            User user = new User();
            user.setId(resultSet.getString("id"));
            user.setFirstName(resultSet.getString("first_name"));
            user.setLastName(resultSet.getString("last_name"));
            user.setPass(resultSet.getString("password"));
            user.setCountry(resultSet.getString("country"));
            user.setAdditionalName(resultSet.getString("additional_name"));
            user.setPicLoc(resultSet.getString("pic_loc"));
            user.setProfession(resultSet.getString("profession"));
            user.setCity(resultSet.getString("city"));
            user.setHeader(resultSet.getString("header"));
            users.add(user);
        }

        return users;
    }
}