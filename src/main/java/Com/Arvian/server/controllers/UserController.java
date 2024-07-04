package Com.Arvian.server.controllers;
import Com.Arvian.server.data_access.EducationDAO;
import Com.Arvian.server.data_access.JobDAO;
import Com.Arvian.server.data_access.TamasDAO;
import Com.Arvian.server.data_access.UserDAO;
import Com.Arvian.server.models.Education;
import Com.Arvian.server.models.TamasInfo;
import Com.Arvian.server.models.User;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

public class UserController {
    private final UserDAO userDAO;
    private final EducationDAO educationDAO;
    private final JobDAO jobDAO;
    private final TamasDAO tamasDAO;
    public UserController() throws SQLException{
        userDAO = new UserDAO();
        educationDAO = new EducationDAO();
        jobDAO = new JobDAO();
        tamasDAO = new TamasDAO();
    }
    public boolean containUser (String ID) {
        if (ID == null) return false;
        try {
            return (userDAO.getUser(ID) != null);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public boolean containUser (String email, String pass) {
        if (email == null || pass == null) return false;
        try {
            return (userDAO.getUser(email, pass) != null);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public String getUserByIdAndPass(String id, String pass) throws SQLException, JsonProcessingException {
        User user = userDAO.getUser(id, pass);
        if (user == null) return null;
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(user);
    }
    public String getUserById(String id) throws SQLException, JsonProcessingException{
        User user = userDAO.getUser(id);
        if (user == null) return null;
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(user);
    }
    public String getTamasInfoById(String id) throws SQLException, JsonProcessingException{
        User user = userDAO.getUser(id);
        if (user == null) return null;
        TamasInfo t = null;
        try{
            t = tamasDAO.getTamasInfoById(id);
        }catch (NullPointerException e){
            return null;
        }
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(t);
    }
    public String getEducations() throws SQLException, JsonProcessingException{
        ArrayList<Education> list = educationDAO.getAllEducations();
        ObjectMapper objectMapper = new ObjectMapper();
        String response = objectMapper.writeValueAsString(list);
        return response;
    }
    public void createUser(String email, String pass, String firstName, String lastName) throws SQLException{
        User u = new User(email, pass, firstName, lastName , "null", "null", "null", "null", "null", "null");
        //User u = new User(email, pass, firstName, lastName);
        if (containUser(email)) userDAO.updateUser(u);
        else userDAO.saveUser(u);
    }
    public void deleteUser(String email) throws SQLException{
        User u = new User();
        u.setId(email);
        userDAO.deleteUser(u);
    }
    public void deleteUsers() throws SQLException {
        userDAO.deleteUsers();
    }
    public String getUsers() throws SQLException, JsonProcessingException {
        ArrayList<User> users = userDAO.getUsers();
        ObjectMapper objectMapper = new ObjectMapper();
        String response = objectMapper.writeValueAsString(users);
        return response;
    }
    public void createTamasInfo(String email, String phoneNumber, String phoneType) throws SQLException{
        TamasInfo t = new TamasInfo(email, phoneNumber, phoneType);
        if (!containUser(email)) throw new SQLException("User does not exist");//TODO:check this and try to refactor it
        else{
            if(tamasDAO.getTamasInfoById(email) == null) tamasDAO.saveTamasInfo(t);
            else tamasDAO.updateTamasInfo(t);
        }
    }
    public void deleteTamasInfo(String email) throws SQLException{
        tamasDAO.deleteTamasInfo(email);
    }

    public void deleteTamasInfos() throws SQLException{
        tamasDAO.deleteTamasInfos();
    }
    public String getTamasInfos() throws SQLException, JsonProcessingException{
        ArrayList<TamasInfo> list = tamasDAO.getTamasInfos();
        ObjectMapper objectMapper = new ObjectMapper();
        String response = objectMapper.writeValueAsString(list);
        return response;
    }

    public void creatEducation(String email, String schoolName, String fieldName) throws SQLException{
        Education e = new Education(email, schoolName, fieldName);
        if (!containUser(email)) throw new SQLException("User does not exist");//TODO:check this and try to refactor it
        else{
            if(educationDAO.getEducationById(email) == null) educationDAO.saveEducation(e);
            else educationDAO.updateEducation(e);
        }
    }

    public void deleteEducation(String email) throws SQLException{
        educationDAO.deleteEducation(email);
    }
    public void deleteEducations() throws SQLException{
        educationDAO.deleteEducations();
    }
    public void updateUser(String id, String pass, String firstName, String lastName, String additionalName, String picLoc, String country, String city, String profession, String header) throws SQLException{
        User user = new User(id, pass, firstName, lastName, additionalName, picLoc, country, city, profession, header);
        userDAO.updateUser(user);
    }
    public void updateTamasInfo(String profLink, String email, String phoneNumber, String phoneType, String address, Date birthday, String siasat) throws SQLException{
        TamasInfo t = new TamasInfo(profLink, email, phoneNumber, phoneType, address, birthday, siasat);
        tamasDAO.updateTamasInfo(t);
    }
}