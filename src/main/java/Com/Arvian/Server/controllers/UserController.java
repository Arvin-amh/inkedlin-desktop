package Com.Arvian.Server.controllers;

import Com.Arvian.Server.data_access.UserDAO;
import Com.Arvian.Server.models.User;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.sql.SQLException;
import java.util.ArrayList;

public class UserController {
    private final UserDAO userDAO;
    public boolean checkUserExists(String username, String password) throws SQLException {
        return userDAO.getUser(username, password) != null;
    }

    public UserController() throws SQLException {
        userDAO = new UserDAO();
    }

    public void createUser(User user) throws SQLException {
        userDAO.saveUser(user);
    }

    public void updateUser(User user) throws SQLException {
        userDAO.updateUser(user);
    }

    public void deleteUser(String userId) throws SQLException {
        User user = userDAO.getUser(userId);
        if (user != null) {
            userDAO.deleteUser(user);
        }
    }

    public String getUsers() throws SQLException, JsonProcessingException {
        ArrayList<User> users = userDAO.getUsers();
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(users);
    }

    public String getUser(String userId) throws SQLException, JsonProcessingException {
        User user = userDAO.getUser(userId);
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(user);
    }
}