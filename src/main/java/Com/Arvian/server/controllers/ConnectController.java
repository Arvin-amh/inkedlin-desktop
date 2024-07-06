package Com.Arvian.server.controllers;

import Com.Arvian.server.data_access.ConnectDAO;
import Com.Arvian.server.models.Connect;

import java.sql.SQLException;
import java.util.ArrayList;

public class ConnectController {
    private ConnectDAO connectDAO;

    public ConnectController() throws SQLException {
        connectDAO = new ConnectDAO();
    }

    public void createConnectionRequest(Connect connect) throws SQLException {
        connectDAO.createConnectionRequest(connect);
    }

    public ArrayList<Connect> getConnectionRequests(String userId) throws SQLException {
        return connectDAO.getConnectionRequests(userId);
    }

    public void updateConnectionRequestStatus(String requestId, String status) throws SQLException {
        connectDAO.updateConnectionRequestStatus(requestId, status);
    }
}