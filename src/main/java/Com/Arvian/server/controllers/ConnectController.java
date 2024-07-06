package Com.Arvian.server.controllers;

import Com.Arvian.server.data_access.ConnectDAO;
import Com.Arvian.server.data_access.FollowDAO;
import Com.Arvian.server.data_access.UserDAO;
import Com.Arvian.server.models.Connect;
import Com.Arvian.server.models.Follow;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.sql.SQLException;
import java.util.ArrayList;

public class ConnectController {
    private final ConnectDAO connectDAO;
    private final UserDAO userDAO;

    public ConnectController() throws SQLException {
        connectDAO = new ConnectDAO();
        userDAO = new UserDAO();
    }

    public void createConnectTable() throws SQLException {
        connectDAO.createConnectTable();
    }

    public void saveConnect(String requester, String receiver) throws SQLException {
        Connect c = new Connect(requester, receiver,  "", "");
        if (userDAO.getUser(requester) == null || userDAO.getUser(receiver) == null) throw new SQLException("User does not exist");
        connectDAO.createConnectionRequest(c);
    }
    public void deleteConnects() throws SQLException {
        connectDAO.deleteConnects();
    }

    public void deleteConnect(String requester, String receiver) throws SQLException {
        Connect c = new Connect(requester, receiver);
        connectDAO.deleteConnect(c);
    }

    public String getConnects() throws SQLException, JsonProcessingException {
        ArrayList<Connect> c = connectDAO.getConnects();
        ObjectMapper objectMapper = new ObjectMapper();
        String response = objectMapper.writeValueAsString(c);
        return response;
    }
    public String getRequesters(String id) throws SQLException, JsonProcessingException {
        ArrayList<Connect> requesters = connectDAO.getRequesters(id);
        ObjectMapper objectMapper = new ObjectMapper();
        String response = objectMapper.writeValueAsString(requesters);
        return response;
    }

    public String getReceivers(String id) throws SQLException, JsonProcessingException {
        ArrayList<Connect> followings = connectDAO.getReceivers(id);
        ObjectMapper objectMapper = new ObjectMapper();
        String response = objectMapper.writeValueAsString(followings);
        return response;
    }
    public  boolean checkConnect(String requester, String receiver) {
        try {
            Connect c = new Connect(requester, receiver);
            return connectDAO.checkConnect(c);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

}
