package com.arvian.client;

import javafx.fxml.Initializable;
import javafx.scene.layout.VBox;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import static com.arvian.client.profileController.toStringArray;

public class MessageController implements Initializable {
    VBox messageVBox;
    public void initialize(URL url, ResourceBundle rb) {
        messageVBox = new VBox();
        ArrayList<Message> messages = new ArrayList<>();
        try {
            messages = getAllMes(HelloApplication.mainUser);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for (Message m: messages) {
            messageVBox.getChildren().add(new MessageBox(m));
        }
    }

    private ArrayList<Message> getAllMes(User user) throws IOException {
        ArrayList <Message> res = new ArrayList<>();
        URL url = new URL("http://localhost:8080/message/" + user.getId());
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestProperty("JWT", HelloApplication.token);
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

        System.out.println(response);

        JSONArray obj = new JSONArray(response);
        String[] messages = toStringArray(obj);

        for (String tt : messages) {
            JSONObject jsonObject = new JSONObject(tt);
            Message m = new Message(jsonObject.getString("id"), jsonObject.getString("sender"), jsonObject.getString("receiver"), jsonObject.getString("text"), jsonObject.getLong("createdAt"));
            res.add(m);
        }

        return res;
    }
}
