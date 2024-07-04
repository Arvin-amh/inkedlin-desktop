package com.arvian.client;

import com.arvian.client.HelloApplication;
import com.arvian.client.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;

public class LoginController{

    @FXML
    private TextField email;

    @FXML
    private Button login;

    @FXML
    private PasswordField pass;

    @FXML
    private Button sign_up;

    @FXML
    private Label warning;

    public void setSign_up(ActionEvent actionEvent) throws Exception{
        HelloApplication tmp = new HelloApplication();
        email.setText("");
        pass.setText("");
        warning.setText("");
        tmp.updateScene("SignIn");
    }

    public void setLogin(ActionEvent actionEvent) throws Exception{
        if(email.getText().length() == 0)
            warning.setText("Email field is empty!");
        else if(pass.getText().length() == 0)
            warning.setText("password field is empty!");
        try{
            URL url = new URL("http://localhost:5432/sessions/" + email.getText() +
                    "/" + pass.getText());
            HttpURLConnection connection = ((HttpURLConnection) url.openConnection());
            connection.setRequestMethod("GET");
            int responseCode = connection.getResponseCode();
            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String inputString;
            StringBuffer responseBuf = new StringBuffer();
            while ((inputString = in.readLine()) != null) {
                responseBuf.append(inputString);
            }
            in.close();
            String response = responseBuf.toString();
            HelloApplication.token = connection.getHeaderField("JWT");
            if (response.equals("username or pass is wrong!")) {
                warning.setText(response);
            }else {
                HelloApplication m = new HelloApplication();
                url = new URL("http://localhost:5432/users/" + email.getText());
                url = new URL("http://localhost:3306/users/" + email.getText());
                connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                responseCode = connection.getResponseCode();
                BufferedReader in1 = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String inputline1;
                StringBuffer response2 = new StringBuffer();
                while ((inputline1 = in1.readLine()) != null) {
                    response2.append(inputline1);
                }
                in.close();
                response = response2.toString();
                JSONObject obj = new JSONObject(response);
                User user = new User(obj.getString("id"), obj.getString("pass"), obj.getString("email"),
                        obj.getString("firstName"), obj.getString("lastName"),
                        obj.getString("addiotionalName"), obj.getString("header"));
                HelloApplication.mainUser = user;
                email.setText("");
                pass.setText("");
                warning.setText("");;
                m.updateScene("FYP");
            }

        }catch (ConnectException e){
            warning.setText("Connection failed!");
        }
    }

}
