package Com.Arvian.server.data_access;

import Com.Arvian.server.models.Education;
import java.sql.*;
import java.util.ArrayList;
import java.util.Optional;

public class EducationDAO {
    private final Connection connection;

    public EducationDAO() throws SQLException {
        connection = DBHandler.getConnection();
        createEducationTable();
    }

    public void createEducationTable() throws SQLException {
        PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS education (id VARCHAR(36) PRIMARY KEY, school_name VARCHAR(255), field_name VARCHAR(255), begin_edu DATE, end_edu DATE, grade DOUBLE PRECISION, description VARCHAR(500), description_anjoman VARCHAR(500), im_studing_this BOOLEAN)");
        statement.executeUpdate();
    }

    public void saveEducation(Education education) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("INSERT INTO education (id, school_name, field_name, begin_edu, end_edu, grade, description, description_anjoman, im_studing_this) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");
        statement.setString(1, education.getUserId());
        statement.setString(2, education.getSchoolName());
        statement.setString(3, education.getFieldName());
        statement.setDate(4, new java.sql.Date(education.getBeginEdu().getTime()));
        statement.setDate(5, new java.sql.Date(education.getEndEdu().getTime()));
        statement.setDouble(6, education.getGrade());
        statement.setString(7, education.getDescription());
        statement.setString(8, education.getDescriptionAnjoman());
        statement.setBoolean(9, education.isImStudingThis());
        statement.executeUpdate();
    }

    public void deleteEducation(String id) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("DELETE FROM education WHERE id = ?");
        statement.setString(1, id);
        statement.executeUpdate();
    }

    public void deleteEducations() throws SQLException{
        PreparedStatement statement = connection.prepareStatement("DELETE FROM education");
        statement.executeUpdate();
    }

    public void updateEducation(Education education) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("UPDATE education SET school_name = ?, field_name = ?, begin_edu = ?, end_edu = ?, grade = ?, description = ?, description_anjoman = ?, im_studing_this = ? WHERE id = ?");
        statement.setString(1, education.getSchoolName());
        statement.setString(2, education.getFieldName());
        statement.setDate(3, new java.sql.Date(education.getBeginEdu().getTime()));
        statement.setDate(4, new java.sql.Date(education.getEndEdu().getTime()));
        statement.setDouble(5, education.getGrade());
        statement.setString(6, education.getDescription());
        statement.setString(7, education.getDescriptionAnjoman());
        statement.setBoolean(8, education.isImStudingThis());
        statement.setString(9, education.getUserId());
        statement.executeUpdate();
    }

    public Optional<Education> getEducationById(String id) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM education WHERE id = ?");
        statement.setString(1, id);
        ResultSet resultSet = statement.executeQuery();

        if (resultSet.next()) {
            Education education = new Education();
            education.setUserId(resultSet.getString("id"));
            education.setSchoolName(resultSet.getString("school_name"));
            education.setFieldName(resultSet.getString("field_name"));
            education.setBeginEdu(resultSet.getDate("begin_edu"));
            education.setEndEdu(resultSet.getDate("end_edu"));
            education.setGrade(resultSet.getDouble("grade"));
            education.setDescription(resultSet.getString("description"));
            education.setDescriptionAnjoman(resultSet.getString("description_anjoman"));
            education.setImStudingThis(resultSet.getBoolean("im_studing_this"));
            return Optional.of(education);
        }

        return Optional.empty(); // Education not found
    }

    public ArrayList<Education> getAllEducations() throws SQLException {
        ArrayList<Education> educations = new ArrayList<>();
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM education");
        ResultSet resultSet = statement.executeQuery();

        while (resultSet.next()) {
            Education education = new Education();
            education.setUserId(resultSet.getString("id"));
            education.setSchoolName(resultSet.getString("school_name"));
            education.setFieldName(resultSet.getString("field_name"));
            education.setBeginEdu(resultSet.getDate("begin_edu"));
            education.setEndEdu(resultSet.getDate("end_edu"));
            education.setGrade(resultSet.getDouble("grade"));
            education.setDescription(resultSet.getString("description"));
            education.setDescriptionAnjoman(resultSet.getString("description_anjoman"));
            education.setImStudingThis(resultSet.getBoolean("im_studing_this"));
            educations.add(education);
        }

        return educations;
    }
}