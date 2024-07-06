package com.arvian.client;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ResourceBundle;

public class MessageBox extends AnchorPane implements Initializable {
    @FXML
    private ImageView profile_avatar;

    @FXML
    private TextArea messageBody;

    @FXML
    private Label username;
    Message message;
    private User user;
    public MessageBox(Message m) {
        user = HelloApplication.mainUser;
        this.message = message;
    }
    public void setProfileName(){
        username.setText(user.getFirstName() + "  " + user.getLastName());
    }

    public void setProfileImage(){
        profile_avatar.setImage(new Image(user.getPicLoc()));
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        messageBody.setText(message.getText());
        setProfileName();
        setProfileImage();
    }
    public static User getUser(String id) throws IOException {
        User user = new User("", "", "", "", "", "");
        try {
            HelloApplication m = new HelloApplication();
            URL url = new URL("http://localhost:8083/users/" + id);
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
            user = new User(obj.getString("id"), obj.getString("pass"),
                    obj.getString("firstName"), obj.getString("lastName"),
                    obj.getString("additionalName"), obj.getString("header"));
            return user;
        }
        catch (ConnectException e) {
            return user;
        }
    }
}
