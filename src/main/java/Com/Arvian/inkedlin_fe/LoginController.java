package Com.Arvian.inkedlin_fe;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.BufferedReader;
import java.io.InputStreamReader;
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
            URL url = new URL("http://localhost:8080/sessions/" + email.getText() +
                    "/" + pass.getText());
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
            HelloApplication.token = con.getHeaderField("JWT");
            if (response.equals("userID or pass is incorrect")) {
                warning.setText("userID or pass is incorrect");
            }

        }catch (){

        }
    }

}
