package com.arvian.client;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ResourceBundle;

public class profileController implements Initializable {
    @FXML
    private Label ProfileName;

    @FXML
    private Button edit_profile;

    @FXML
    private Button followers_button;

    @FXML
    private Label followers_count;

    @FXML
    private Button following_button;

    @FXML
    private Label following_count;

    @FXML
    private ImageView profileImage;
    private User user;
    @Override
    public void initialize(URL a, ResourceBundle r){
        try {
            NumFollowers();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            NumFollowing();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        user = HelloApplication.mainUser;
        setProfileName();
        setProfileImage();
    }

    public void NumFollowers() throws IOException {
        try {
            String response;
            URL url = new URL("http://localhost:8083/follows");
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
            response = response1.toString();

            JSONArray jsonObject = new JSONArray(response);
            String[] follows = toStringArray(jsonObject);
            int res = 0;
            for (String t: follows) {
                JSONObject obj = new JSONObject(t);
                Follow f = new Follow(obj.getString("follower"), obj.getString("followed"));
                if (f.getFollowed().equals(user.getId()))
                    res++;
            }
            followers_count.setText("" + res);
        }
        catch (ConnectException e) {
            System.out.println("Connection failed");
        }
    }
    public void NumFollowing() throws IOException {
        try {
            String response;
            URL url = new URL("http://localhost:8083/follows");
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
            response = response1.toString();

            JSONArray jsonObject = new JSONArray(response);
            String[] follows = toStringArray(jsonObject);
            int res = 0;
            for (String t: follows) {
                JSONObject obj = new JSONObject(t);
                Follow f = new Follow(obj.getString("follower"), obj.getString("followed"));
                if (f.getFollower().equals(user.getId()))
                    res++;
            }
            following_count.setText("" + res);
        }
        catch (ConnectException e) {
            System.out.println("Connection failed");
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
    public void setFollowers_button(ActionEvent actionEvent) throws Exception{
        HelloApplication tmp = new HelloApplication();
        following_count.setText("");
        followers_count.setText("");
        tmp.updateScene("Followers");
    }
    public void setFollowing_button(ActionEvent actionEvent) throws Exception{
        HelloApplication tmp = new HelloApplication();
        following_count.setText("");
        followers_count.setText("");
        tmp.updateScene("Following");
    }
    public void setEdit_profile(ActionEvent actionEvent) throws Exception{
        HelloApplication tmp = new HelloApplication();
        following_count.setText("");
        followers_count.setText("");
        tmp.updateScene("EditProfile");
    }

    public void setProfileName(){
        ProfileName.setText(user.getFirstName() + "  " + user.getLastName());
    }

    public void setProfileImage(){
        profileImage.setImage(new Image(user.getPicLoc()));
    }
}
