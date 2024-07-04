package com.arvian.client;

import com.arvian.client.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketException;
import java.net.URL;
import java.util.ResourceBundle;

public class SignUpController implements Initializable {

    @FXML
    private TextField confirm_pass;

    @FXML
    private TextField email;

    @FXML
    private Label eror;

    @FXML
    private TextField familyname;

    @FXML
    private TextField name;

    @FXML
    private TextField pass;

    @FXML
    private Button signup_button;
    @FXML
    private Label warning;
    @FXML
    private Label SuccessL;

    @Override
    public void initialize(URL a, ResourceBundle r){

    }
    public void setSignup_button(ActionEvent actionEvent) throws Exception{
        if((email.getText().length() == 0) || (name.getText().length() == 0) || (familyname.getText().length() == 0)
            || (pass.getText().length() == 0) || (confirm_pass.getText().length() == 0))
            warning.setText("Fill out all the fields to continue!");
        else if(!(email.getText().contains("@")))
            warning.setText("email is invalid!");
        else if((pass.getText().length() < 6) || !(pass.getText().equals(confirm_pass.getText())))
            warning.setText(("password is invalid!"));
        else{
            try {
                URL url = new URL("http://localhost:8080/users");
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");

                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String inputline;
                StringBuffer response1 = new StringBuffer();
                while ((inputline = in.readLine()) != null) {
                    response1.append(inputline);
                }
                in.close();
                String response = response1.toString();
                JSONArray jsonObject = new JSONArray(response);
                String[] users = toStringArray(jsonObject);
                boolean repeated = false;
                for (String t : users) {
                    JSONObject obj = new JSONObject(t);
                    User user = new User(obj.getString("id"), obj.getString("pass"), obj.getString("firstName"), obj.getString("lastName"));
                    if (user.getId().equals(email.getText()) && email.getText().length() != 0) {
                        repeated = true;
                        break;
                    }
                }
                if (repeated) {
                    warning.setText("this Email already exists!");
                } else {
                    User user = new User(email.getText(), pass.getText(), name.getText(), familyname.getText());
                    url = new URL("http://localhost:8080/users");
                    connection = (HttpURLConnection) url.openConnection();
                    ObjectMapper objectMapper = new ObjectMapper();
                    String json = objectMapper.writeValueAsString(user);

                    byte[] postDataBytes = json.getBytes();

                    connection.setRequestMethod("POST");
                    connection.setDoOutput(true);
                    connection.getOutputStream().write(postDataBytes);

                    in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                    StringBuilder sb = new StringBuilder();
                    for (int c; (c = in.read()) > 0; )
                        sb.append((char) c);
                    response = sb.toString();


                    if (response.equals("Done")) {
                        email.setText("");
                        name.setText("");
                        familyname.setText("");
                        pass.setText("");
                        confirm_pass.setText("");
                        warning.setText("");
                        HelloApplication tmp = new HelloApplication();
                        tmp.updateScene("Login");
                    } else
                        warning.setText("Server error");

                }
            }catch (SocketException b) {
                warning.setText("Client and Server are not connected");
            }catch (IOException e){
                warning.setText("Connection failed!");
            }
        }
    }
    public static String[] toStringArray(JSONArray array) {
        if(array == null)
            return new String[0];

        String[] arr = new String[array.length()];
        for(int i = 0; i < arr.length; i++)
            arr[i] = array.optString(i);
        return arr;
    }

}