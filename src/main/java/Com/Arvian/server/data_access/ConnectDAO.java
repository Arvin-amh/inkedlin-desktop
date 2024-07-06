`package Com.Arvian.server.data_access;

import Com.Arvian.server.models.Connect;
import Com.Arvian.server.models.Follow;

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
    public void deleteConnects() throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM connections");
        preparedStatement.executeUpdate();
    }
    public void deleteConnect(Connect c) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM connections WHERE requester = ? AND receiver = ?");
        preparedStatement.setString(1, c.getRequester());
        preparedStatement.setString(2, c.getReceiver());
        preparedStatement.executeUpdate();
    }
    public ArrayList<Connect> getConnects() throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM connections");
        ResultSet resultSet = preparedStatement.executeQuery();
        ArrayList<Connect> cc = new ArrayList<>();
        while (resultSet.next()) {
            Connect c = new Connect();
            c.setRequester(resultSet.getString("follower"));
            c.setReceiver(resultSet.getString("followed"));
            cc.add(c);
        }
        return cc;
    }


    public void updateConnectionRequestStatus(String requestId, String status) throws SQLException {
        String sql = "UPDATE connections SET status = ? WHERE id = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, status);
        statement.setString(2, requestId);
        statement.executeUpdate();
    }

    public ArrayList<Connect> getRequesters(String id) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM connections WHERE receiver = ?");
        preparedStatement.setString(1, id);
        ResultSet resultSet = preparedStatement.executeQuery();
        ArrayList<Connect> cc = new ArrayList<>();
        while (resultSet.next()) {
            Connect c = new Connect();
            c.setRequester(resultSet.getString("follower"));
            c.setReceiver(resultSet.getString("followed"));
            cc.add(c);
        }
        return cc;
    }

    public ArrayList<Connect> getReceivers(String id) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM connections WHERE requester = ?");
        preparedStatement.setString(1, id);
        ResultSet resultSet = preparedStatement.executeQuery();
        ArrayList<Connect> cc = new ArrayList<>();
        while (resultSet.next()) {
            Connect c = new Connect();
            c.setRequester(resultSet.getString("follower"));
            c.setReceiver(resultSet.getString("followed"));
            cc.add(c);
        }
        return cc;
    }

    public boolean checkConnect(Connect c) throws SQLException{
        PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM connections WHERE requester = ? AND receiver = ?");
        preparedStatement.setString(1, c.getRequester());
        preparedStatement.setString(2, c.getReceiver());
        ResultSet resultSet = preparedStatement.executeQuery();
        boolean isFollowing = resultSet.next();
        return isFollowing;
    }
}