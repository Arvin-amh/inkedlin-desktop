package Com.Arvian.Server.data_access;

import Com.Arvian.Server.models.TamasInfo;
import java.sql.*;
import java.util.ArrayList;
import java.util.Optional;

public class TamasDAO {
    private final Connection connection;

    public TamasDAO() throws SQLException {
        this.connection = DriverManager.getConnection("your_database_url");
    }

    public void createTamasTable() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS tamas (userid VARCHAR(36) PRIMARY KEY, profLink VARCHAR(255), email VARCHAR(255), phoneNumber VARCHAR(255), phoneType VARCHAR(255), Address VARCHAR(255), birthday DATE, Siasat VARCHAR(255))");
        statement.executeUpdate();
    }

    public void saveTamasInfo(TamasInfo tamasInfo) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("INSERT INTO tamas VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
        statement.setString(1, tamasInfo.getUserId());
        statement.setString(2, tamasInfo.getProfLink());
        statement.setString(3, tamasInfo.getEmail());
        statement.setString(4, tamasInfo.getPhoneNumber());
        statement.setString(5, tamasInfo.getPhoneType());
        statement.setString(6, tamasInfo.getAddress());
        statement.setDate(7, new java.sql.Date(tamasInfo.getBirthday().getTime()));
        statement.setString(8, tamasInfo.getSiasat());
        statement.executeUpdate();
    }

    public void deleteTamasInfo(String userId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("DELETE FROM tamas WHERE userid = ?");
        statement.setString(1, userId);
        statement.executeUpdate();
    }

    public void updateTamasInfo(TamasInfo tamasInfo) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("UPDATE tamas SET profLink = ?, email = ?, phoneNumber = ?, phoneType = ?, Address = ?, birthday = ?, Siasat = ? WHERE userid = ?");
        statement.setString(1, tamasInfo.getProfLink());
        statement.setString(2, tamasInfo.getEmail());
        statement.setString(3, tamasInfo.getPhoneNumber());
        statement.setString(4, tamasInfo.getPhoneType());
        statement.setString(5, tamasInfo.getAddress());
        statement.setDate(6, new java.sql.Date(tamasInfo.getBirthday().getTime()));
        statement.setString(7, tamasInfo.getSiasat());
        statement.setString(8, tamasInfo.getUserId());
        statement.executeUpdate();
    }

    public Optional<TamasInfo> getTamasInfoById(String userId) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM tamas WHERE userid = ?");
        statement.setString(1, userId);
        ResultSet resultSet = statement.executeQuery();

        if (resultSet.next()) {
            TamasInfo tamasInfo = new TamasInfo();
            tamasInfo.setUserId(resultSet.getString("userid"));
            tamasInfo.setProfLink(resultSet.getString("profLink"));
            tamasInfo.setEmail(resultSet.getString("email"));
            tamasInfo.setPhoneNumber(resultSet.getString("phoneNumber"));
            tamasInfo.setPhoneType(resultSet.getString("phoneType"));
            tamasInfo.setAddress(resultSet.getString("Address"));
            tamasInfo.setBirthday(resultSet.getDate("birthday"));
            tamasInfo.setSiasat(resultSet.getString("Siasat"));
            return Optional.of(tamasInfo);
        }

        return Optional.empty(); // TamasInfo not found
    }

    public ArrayList<TamasInfo> getAllTamasInfo() throws SQLException {
        ArrayList<TamasInfo> tamasInfos = new ArrayList<>();
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM tamas");
        ResultSet resultSet = statement.executeQuery();

        while (resultSet.next()) {
            TamasInfo tamasInfo = new TamasInfo();
            tamasInfo.setUserId(resultSet.getString("userid"));
            tamasInfo.setProfLink(resultSet.getString("profLink"));
            tamasInfo.setEmail(resultSet.getString("email"));
            tamasInfo.setPhoneNumber(resultSet.getString("phoneNumber"));
            tamasInfo.setPhoneType(resultSet.getString("phoneType"));
            tamasInfo.setAddress(resultSet.getString("Address"));
            tamasInfo.setBirthday(resultSet.getDate("birthday"));
            tamasInfo.setSiasat(resultSet.getString("Siasat"));
            tamasInfos.add(tamasInfo);
        }

        return tamasInfos;
    }
}