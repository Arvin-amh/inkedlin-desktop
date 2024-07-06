package Com.Arvian.server.controllers;

import Com.Arvian.server.data_access.SkillDAO;
import Com.Arvian.server.data_access.UserDAO;
import Com.Arvian.server.models.Follow;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.sql.SQLException;
import java.util.ArrayList;

public class SkillsController {
    private final SkillDAO skillDAO;
    private final UserDAO userDAO;
    public SkillsController() throws SQLException {
        skillDAO = new SkillDAO();
        userDAO = new UserDAO();
    }
    public boolean containSkill(String skill) {
        if(skill == null)
            return false;
        try {
            return (skillDAO.getSkill(skill) != null);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void createSkillTable() throws SQLException {
        skillDAO.createSkillTable();
    }
    public void saveSkill(String user, String skill) throws SQLException {
        if (userDAO.getUser(user) == null || !containSkill(skill)) throw new SQLException("user and the skill can't be matched!");
        skillDAO.saveSkill(user, skill);
    }
    public void deleteSkills() throws SQLException {
        skillDAO.deleteSkills();
    }

    public void deleteSkill(String user, String skill) throws SQLException {
        skillDAO.deleteSkill(user, skill);
    }
    public String getSkills() throws SQLException, JsonProcessingException {
        ArrayList<String> skillha = skillDAO.getSkills();
        ObjectMapper objectMapper = new ObjectMapper();
        String response = objectMapper.writeValueAsString(skillha);
        return response;
    }

    public String getSkills(String user) throws SQLException, JsonProcessingException {
        ArrayList<String> skillha = skillDAO.getSkills(user);
        ObjectMapper objectMapper = new ObjectMapper();
        String response = objectMapper.writeValueAsString(skillha);
        return response;
    }
}
