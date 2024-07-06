`package Com.Arvian.server.data_access;

import Com.Arvian.server.models.Connect;
import java.sql.*;
import java.util.ArrayList;

public class ConnectDAO {
    private Connection connection;


    public ConnectDAO() throws SQLException {
        connection = DBHandler.getConnection();
        createConnectTable();
    }
    public void createConnectTable() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS connections (id SERIAL PRIMARY KEY, user_id VARCHAR(36), connection_id VARCHAR(36), status VARCHAR(36))");
        statement.executeUpdate();
    }

    public void createConnectionRequest(Connect connect) throws SQLException {
        String sql = "INSERT INTO connections (requester, receiver, status, note) VALUES (?, ?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, connect.getRequester());
        statement.setString(2, connect.getReceiver());
        statement.setString(3, connect.getStatus());
        statement.setString(4, connect.getNote());
        statement.executeUpdate();
    }

    public ArrayList<Connect> getConnectionRequests(String userId) throws SQLException {
        String sql = "SELECT * FROM connections WHERE receiver = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, userId);
        ResultSet resultSet = statement.executeQuery();

        ArrayList<Connect> connectionRequests = new ArrayList<>();
        while (resultSet.next()) {
            Connect connect = new Connect();
            connect.setRequester(resultSet.getString("requester"));
            connect.setReceiver(resultSet.getString("receiver"));
            connect.setStatus(resultSet.getString("status"));
            connect.setNote(resultSet.getString("note"));
            connectionRequests.add(connect);
        }

        return connectionRequests;
    }

    public void updateConnectionRequestStatus(String requestId, String status) throws SQLException {
        String sql = "UPDATE connections SET status = ? WHERE id = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, status);
        statement.setString(2, requestId);
        statement.executeUpdate();
    }
}