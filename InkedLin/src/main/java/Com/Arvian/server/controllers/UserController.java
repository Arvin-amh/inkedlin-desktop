package Com.Arvian.server.controllers;
import Com.Arvian.server.data_access.EducationDAO;
import Com.Arvian.server.data_access.JobDAO;
import Com.Arvian.server.data_access.TamasDAO;
import Com.Arvian.server.data_access.UserDAO;
import Com.Arvian.server.models.Education;
import Com.Arvian.server.models.TamasInfo;
import Com.Arvian.server.models.User;
import java.sql.SQLException;
import java.util.ArrayList;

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

    public String getUserByIdAndPass(String id, String pass) throws SQLException {
        User user = userDAO.getUser(id, pass);
        if (user == null) return null;
        return userToJson(user);
    }

    public String getUserById(String id) throws SQLException {
        User user = userDAO.getUser(id);
        if (user == null) return null;
        return userToJson(user);
    }

    public String getTamasInfoById(String id) throws SQLException {
        User user = userDAO.getUser(id);
        if (user == null) return null;
        TamasInfo t;
        try {
            t = tamasDAO.getTamasInfoById(id);
        } catch (NullPointerException e) {
            return null;
        }
        return tamasInfoToJson(t);
    }

    public String getEducations() throws SQLException {
        ArrayList<Education> list = educationDAO.getAllEducations();
        return listToJson(list);
    }

    public void createUser(String email, String pass, String firstName, String lastName) throws SQLException {
        User u = new User(email, pass, firstName, lastName);
        if (containUser(email)) userDAO.updateUser(u);
        else userDAO.saveUser(u);
    }

    public void deleteUser(String email) throws SQLException {
        User u = new User();
        u.setId(email);
        userDAO.deleteUser(u);
    }

    public void updateUser(String id, String pass, String firstName, String lastName, String additionalName, String picLoc, String country, String city, String profession, String header) throws SQLException {
        User user = new User(id, pass, firstName, lastName, additionalName,picLoc,country,city,profession, header);
        userDAO.updateUser(user);
    }

    public void deleteUsers() throws SQLException {
        userDAO.deleteUsers();
    }

    public String getUsers() throws SQLException {
        ArrayList<User> users = userDAO.getUsers();
        return listToJson(users);
    }

    public void createTamasInfo(String profLink, String email, String phoneNumber, String phoneType, String address, String siasat) throws SQLException {
        TamasInfo t = new TamasInfo(profLink, email, phoneNumber, phoneType, address, siasat);

        if (!containUser(email)) {

            System.out.println("User does not exist");
            throw new SQLException("User does not exist");
        }//TODO:check this and try to refactor it

        else {
            if(tamasDAO.getTamasInfoById(email) == null) tamasDAO.saveTamasInfo(t);
            else tamasDAO.updateTamasInfo(t);
        }
    }

    public void deleteTamasInfo(String email) throws SQLException {
        tamasDAO.deleteTamasInfo(email);
    }

    public void deleteTamasInfos() throws SQLException {
        tamasDAO.deleteTamasInfos();
    }

    public String getTamasInfos() throws SQLException {
        ArrayList<TamasInfo> list = tamasDAO.getTamasInfos();
        return listToJson(list);
    }

    public void creatEducation(String email, String schoolName, String fieldName, double grade, String description, String descriptionAnjoman, boolean imStudingThis) throws SQLException {
        Education e = new Education(email, schoolName, fieldName, grade, description, descriptionAnjoman, imStudingThis);
        if (!containUser(email)) throw new SQLException("User does not exist");//TODO:check this and try to refactor it
        else {
            if(educationDAO.getEducationById(email) == null) educationDAO.saveEducation(e);
            else educationDAO.updateEducation(e);
        }
    }

    public void deleteEducation(String email) throws SQLException {
        educationDAO.deleteEducation(email);
    }

    public void deleteEducations() throws SQLException {
        educationDAO.deleteEducations();
    }

    private String userToJson(User user) {
        return "{"
                + "\"id\":\"" + user.getId() + "\","
                + "\"pass\":\"" + user.getPass() + "\","
                + "\"firstName\":\"" + user.getFirstName() + "\","
                + "\"lastName\":\"" + user.getLastName() + "\","
                + "\"additionalName\":\"" + user.getAdditionalName() + "\","
                + "\"header\":\"" + user.getHeader() + "\""
                + "}";
    }

    private String tamasInfoToJson(TamasInfo tamasInfo) {
        return "{"
                + "\"email\":\"" + tamasInfo.getEmail() + "\","
                + "\"profLink\":\"" + tamasInfo.getProfLink() + "\","
                + "\"phoneNumber\":\"" + tamasInfo.getPhoneNumber() + "\","
                + "\"phoneType\":\"" + tamasInfo.getPhoneType() + "\","
                + "\"address\":\"" + tamasInfo.getAddress() + "\","
                + "\"siasat\":\"" + tamasInfo.getSiasat() + "\""
                + "}";
    }

    private <T> String listToJson(ArrayList<T> list) {
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            T item = list.get(i);
            if (i > 0) json.append(",");
            if (item instanceof User) {
                json.append(userToJson((User) item));
            } else if (item instanceof TamasInfo) {
                json.append(tamasInfoToJson((TamasInfo) item));
            } else if (item instanceof Education) {
                json.append(educationToJson((Education) item));
            }
        }
        json.append("]");
        return json.toString();
    }

    private String educationToJson(Education education) {
        return "{"
                + "\"email\":\"" + education.getUserId() + "\","
                + "\"schoolName\":\"" + education.getSchoolName() + "\","
                + "\"fieldName\":\"" + education.getFieldName() + "\","
                + "\"grade\":\"" + education.getGrade() + "\","
                + "\"description\":\"" + education.getDescription() + "\","
                + "\"descriptionAnjoman\":\"" + education.getDescriptionAnjoman() + "\","
                + "\"imStudingThis\":\"" + education.isImStudingThis() + "\""
                + "}";
    }
}
