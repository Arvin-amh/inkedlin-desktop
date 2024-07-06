package Com.Arvian.server.data_access;

import Com.Arvian.server.models.TamasInfo;
import java.sql.*;
import java.util.ArrayList;

public class TamasDAO {
    private final Connection connection;

    public TamasDAO() throws SQLException {
        connection = DBHandler.getConnection();
        createTamasTable();
    }

    public void createTamasTable() throws SQLException {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS tamas (" +
                "email VARCHAR(255) PRIMARY KEY, " +
                "profLink VARCHAR(255), " +
                "phoneNumber VARCHAR(255), " +
                "phoneType VARCHAR(255), " +
                "address VARCHAR(255), " +
                "siasat VARCHAR(255))";
        try (PreparedStatement statement = connection.prepareStatement(createTableSQL)) {
            statement.executeUpdate();
        }
    }

    public void saveTamasInfo(TamasInfo tamasInfo) throws SQLException {
        String insertSQL = "INSERT INTO tamas (email, profLink, phoneNumber, phoneType, address, siasat) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(insertSQL)) {
            statement.setString(1, tamasInfo.getEmail());
            statement.setString(2, tamasInfo.getProfLink());
            statement.setString(3, tamasInfo.getPhoneNumber());
            statement.setString(4, tamasInfo.getPhoneType());
            statement.setString(5, tamasInfo.getAddress());
            statement.setString(6, tamasInfo.getSiasat());
            statement.executeUpdate();
        }
    }

    public void deleteTamasInfo(String email) throws SQLException {
        String deleteSQL = "DELETE FROM tamas WHERE email = ?";
        try (PreparedStatement statement = connection.prepareStatement(deleteSQL)) {
            statement.setString(1, email);
            statement.executeUpdate();
        }
    }

    public void deleteTamasInfos() throws SQLException {
        String deleteAllSQL = "DELETE FROM tamas";
        try (PreparedStatement statement = connection.prepareStatement(deleteAllSQL)) {
            statement.executeUpdate();
        }
    }

    public void updateTamasInfo(TamasInfo tamasInfo) throws SQLException {
        String updateSQL = "UPDATE tamas SET profLink = ?, phoneNumber = ?, phoneType = ?, address = ?, siasat = ? WHERE email = ?";
        try (PreparedStatement statement = connection.prepareStatement(updateSQL)) {
            statement.setString(1, tamasInfo.getProfLink());
            statement.setString(2, tamasInfo.getPhoneNumber());
            statement.setString(3, tamasInfo.getPhoneType());
            statement.setString(4, tamasInfo.getAddress());
            statement.setString(5, tamasInfo.getSiasat());
            statement.setString(6, tamasInfo.getEmail());
            statement.executeUpdate();
        }
    }

    public TamasInfo getTamasInfoById(String email) throws SQLException {
        String selectSQL = "SELECT * FROM tamas WHERE email = ?";
        try (PreparedStatement statement = connection.prepareStatement(selectSQL)) {
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                TamasInfo tamasInfo = new TamasInfo();
                tamasInfo.setEmail(resultSet.getString("email"));
                tamasInfo.setProfLink(resultSet.getString("profLink"));
                tamasInfo.setPhoneNumber(resultSet.getString("phoneNumber"));
                tamasInfo.setPhoneType(resultSet.getString("phoneType"));
                tamasInfo.setAddress(resultSet.getString("address"));
                tamasInfo.setSiasat(resultSet.getString("siasat"));
                return tamasInfo;
            }
        }
        return null; // TamasInfo not found
    }

    public ArrayList<TamasInfo> getTamasInfos() throws SQLException {
        ArrayList<TamasInfo> tamasInfos = new ArrayList<>();
        String selectAllSQL = "SELECT * FROM tamas";
        try (PreparedStatement statement = connection.prepareStatement(selectAllSQL);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                TamasInfo tamasInfo = new TamasInfo();
                tamasInfo.setEmail(resultSet.getString("email"));
                tamasInfo.setProfLink(resultSet.getString("profLink"));
                tamasInfo.setPhoneNumber(resultSet.getString("phoneNumber"));
                tamasInfo.setPhoneType(resultSet.getString("phoneType"));
                tamasInfo.setAddress(resultSet.getString("address"));
                tamasInfo.setSiasat(resultSet.getString("siasat"));
                tamasInfos.add(tamasInfo);
            }
        }
        return tamasInfos;
    }
}
