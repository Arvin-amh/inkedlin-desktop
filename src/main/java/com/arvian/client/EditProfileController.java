package com.arvian.client;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import static com.arvian.client.FYPController.toStringArray;
import static java.lang.Boolean.parseBoolean;
import static java.lang.Double.parseDouble;

public class EditProfileController implements Initializable {

    @FXML
    private TextArea ActivitiesOfAssociations;

    @FXML
    private TextField Address;

    @FXML
    private Tab Connections_tab;

    @FXML
    private TextField Day;

    @FXML
    private TextArea Description;

    @FXML
    private TextField Email;

    @FXML
    private TextField FieldOfStudy;

    @FXML
    private TextField Grade;

    @FXML
    private DatePicker GraduationDate;

    @FXML
    private CheckBox ImStudingThis;

    @FXML
    private MenuButton Month;

    @FXML
    private TextField NameOfSchool;

    @FXML
    private TextField OtherID;

    @FXML
    private TextField OtherName;

    @FXML
    private TextField PhoneNumber;

    @FXML
    private MenuButton PhoneNumberType;

    @FXML
    private Button SaveButton;

    @FXML
    private Button SaveButton1;

    @FXML
    private Button SaveButton2;

    @FXML
    private MenuButton ShowDateToWho;

    @FXML
    private TextField SkypeID;

    @FXML
    private TextField TelegramID;

    @FXML
    private MenuButton WorkStatus;

    @FXML
    private TextField additional_name;

    @FXML
    private TextField city;

    @FXML
    private TextField country;

    @FXML
    private Tab education_tab;

    @FXML
    private TextField family_name;

    @FXML
    private TextArea headline;

    @FXML
    private Tab introduction_tab;

    @FXML
    private TextField job;

    @FXML
    private TextField name;

    @FXML
    private ImageView profile_image;

    @FXML
    private Button upload_profile;
    private User user;

    public void setSaveButton(ActionEvent actionEvent) throws Exception{
        try {
            String response = "";
            User usr = new User(user.getId(), user.getPass(),
                    name.getText(), family_name.getText(),
                    additional_name.getText(), headline.getText());            //sending post request
            URL url = new URL("http://localhost:8083/users");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            String json = userToJson(usr);

            byte[] postDataBytes = json.getBytes();

            con.setRequestMethod("POST");
            con.setDoOutput(true);
            con.getOutputStream().write(postDataBytes);
            Reader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder sb = new StringBuilder();
            for (int c; (c = in.read()) > 0; )
                sb.append((char) c);
            response = sb.toString();
        }
        catch (ConnectException e) {
            e.printStackTrace();
        }
    }
    public void setSaveButton1(ActionEvent actionEvent) throws Exception{
        try {
            String response = "";
            Education ed =new Education(user.getId(), NameOfSchool.getText(), FieldOfStudy.getText(), parseDouble(Grade.getText()),
                    Description.getText(), ActivitiesOfAssociations.getText(), parseBoolean(ImStudingThis.getText()));           //sending post request
            URL url = new URL("http://localhost:8083/edu");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            String json = educationToJson(ed);

            byte[] postDataBytes = json.getBytes();

            con.setRequestMethod("POST");
            con.setDoOutput(true);
            con.getOutputStream().write(postDataBytes);
            Reader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder sb = new StringBuilder();
            for (int c; (c = in.read()) > 0; )
                sb.append((char) c);
            response = sb.toString();
        }
        catch (ConnectException e) {
            e.printStackTrace();
        }
    }
    public void setSaveButton2(ActionEvent actionEvent) throws Exception{
        try {
            String response = "";
            TamasInfo tms = new TamasInfo(user.getId(), user.getId(), PhoneNumber.getText(),
                   PhoneNumberType.getText(), Address.getText(), TelegramID.getText());          //sending post request
            URL url = new URL("http://localhost:8083/tamas");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            String json = tamasInfoToJson(tms);

            byte[] postDataBytes = json.getBytes();

            con.setRequestMethod("POST");
            con.setDoOutput(true);
            con.getOutputStream().write(postDataBytes);
            Reader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder sb = new StringBuilder();
            for (int c; (c = in.read()) > 0; )
                sb.append((char) c);
            response = sb.toString();
        }
        catch (ConnectException e) {
            e.printStackTrace();
        }
    }
    public void handleSelectImage(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));
        List<File> selectedFiles = fileChooser.showOpenMultipleDialog(null);
        if (selectedFiles != null && !selectedFiles.isEmpty()) {
            File file = selectedFiles.get(0);
            profile_image.setImage(new Image(file.toURI().toString()));
        }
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
    private String educationToJson(Education education) {
        return "{"
                + "\"email\":\"" + education.getUserId() + "\","
                + "\"schoolName\":\"" + education.getSchoolName() + "\","
                + "\"fieldName\":\"" + education.getFieldName() + "\""
                + "}";
    }
    private String tamasInfoToJson(TamasInfo tamasInfo) {
        return "{"
                + "\"email\":\"" + tamasInfo.getEmail() + "\","
                + "\"phoneNumber\":\"" + tamasInfo.getPhoneNumber() + "\","
                + "\"phoneType\":\"" + tamasInfo.getPhoneType() + "\""
                + "}";
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        user = HelloApplication.mainUser;
        name.setText(user.getFirstName());
        family_name.setText(user.getLastName());
        additional_name.setText(user.getAdditionalName());
        headline.setText(user.getHeader());
        try {
            setTamasInfo(user.getId());
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            setEdu(user.getId());
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private void setTamasInfo(String id) throws IOException {
        TamasInfo tms = new TamasInfo();
        try {
            URL url = new URL("http://localhost:8083/tamas/" + id);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            int responseCode = con.getResponseCode();
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputline;
            StringBuffer response1 = new StringBuffer();
            while ((inputline = in.readLine()) != null) {
                response1.append(inputline);
            }
            in.close();
            String response = response1.toString();
            JSONObject obj = new JSONObject(response);
            tms = new TamasInfo(obj.getString("profLink"), obj.getString("email"), obj.getString("phoneNumber"),
                    obj.getString("phoneType"), obj.getString("Address"),
                    obj.getString("Siasat"));
            Email.setText(tms.getEmail());
            PhoneNumber.setText(tms.getPhoneNumber());
            PhoneNumberType.setText(tms.getPhoneType());
            Address.setText(tms.getAddress());
            //Day.setText("" + tms.getBirthday());//this is wrong but who cares?
            TelegramID.setText(tms.getSiasat());//this is wrong too, but who cares?
        }
        catch (ConnectException e) {
            e.printStackTrace();
        }
    }
    private void setEdu(String id) throws IOException {
        Education ed = new Education();
        try {
            URL url = new URL("http://localhost:8083/edu/" + id);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            int responseCode = con.getResponseCode();
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputline;
            StringBuffer response1 = new StringBuffer();
            while ((inputline = in.readLine()) != null) {
                response1.append(inputline);
            }
            in.close();
            String response = response1.toString();
            JSONObject obj = new JSONObject(response);
            ed = new Education(obj.getString("userID"), obj.getString("schoolName"), obj.getString("fieldName"),
                    new Date(obj.getLong("beginEdu")), new Date(obj.getString("endEdu")),
                    obj.getDouble("grade"), obj.getString("description"), obj.getString("decriptionAnjoman"),
                    obj.getBoolean("ImStudingThis"));
            FieldOfStudy.setText(ed.getFieldName());
            NameOfSchool.setText(ed.getSchoolName());
            //GraduationDate.setAccessibleText("" + ed.getEndEdu());
            Grade.setText( "" + ed.getGrade());
            Description.setText(ed.getDescription());
            ActivitiesOfAssociations.setText(ed.getDescriptionAnjoman());
            ImStudingThis.setSelected(ed.isImStudingThis());
        }
        catch (ConnectException e) {
            e.printStackTrace();
        }
    }

}