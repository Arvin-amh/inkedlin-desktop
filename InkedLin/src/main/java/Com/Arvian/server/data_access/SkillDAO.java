package Com.Arvian.server.data_access;

import Com.Arvian.server.models.Follow;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SkillDAO {
    private final Connection connection;
    public SkillDAO() throws SQLException {
        connection = DBHandler.getConnection();
        createSkillTable();
    }
    public void createSkillTable() throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS skills (user VARCHAR(36), skill VARCHAR(36), PRIMARY KEY (user, skill))");
        preparedStatement.executeUpdate();
    }
    public void saveSkill(String user, String skill) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO skills (user, skill) VALUES (?, ?)");
        preparedStatement.setString(1, user);
        preparedStatement.setString(2, skill);
        preparedStatement.executeUpdate();
    }
    public void deleteSkills() throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM skills");
        preparedStatement.executeUpdate();
    }

    public void deleteSkill(String user, String skill) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM skills WHERE user = ? AND skill = ?");
        preparedStatement.setString(1, user);
        preparedStatement.setString(2, skill);
        preparedStatement.executeUpdate();
    }

    public String getSkill(String skill) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM skills WHERE skill = ?");
        statement.setString(1, skill);
        ResultSet resultSet = statement.executeQuery();
        if(resultSet.next()){
            return skill;
        }
        return null;
    }

    public ArrayList<String> getSkills() throws SQLException{
        PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM skills");
        ResultSet resultSet = preparedStatement.executeQuery();
        ArrayList<String> skillha = new ArrayList<>();
        while (resultSet.next()) {
            skillha.add(resultSet.getString("skill"));
        }
        return skillha;
    }
    public ArrayList<String> getSkills(String user) throws SQLException{
        PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM skills WHERE user = ?");
        preparedStatement.setString(1, user);
        ResultSet resultSet = preparedStatement.executeQuery();
        ArrayList<String> skillha = new ArrayList<>();
        while (resultSet.next()) {
            skillha.add(resultSet.getString("skill"));
        }
        return skillha;
    }
}
