package com.arvian.client;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.ResourceBundle;

public class PostBox extends BorderPane {
    @FXML
    private TextField comment_;

    @FXML
    private ImageView comment_list;

    @FXML
    private ImageView forward;

    @FXML
    private ImageView image;

    @FXML
    private Label like_count;
    //@FXML
    private Label comment_count;

    @FXML
    private ImageView like_list;

    @FXML
    private ImageView profile_avatar;

    @FXML
    private TextArea text;

    @FXML
    private Label username;
    private User user;
    private Post post;
    ArrayList<Like> likes;
    ArrayList<Comment> comments;

    public PostBox(Post pst) throws IOException{
        this.post = pst;
        this.user = getUser(post.getOwnerId());
        setProfileName();
        setProfileImage();
        like_count.setText("" + numLikes(post.getPostId()));
        comment_count.setText("" + numComments(post.getPostId()));
        text.setText(post.getText());
        likes = Likelist(post.getPostId());
        comments = Commentlist(post.getPostId());
    }

    public void setProfileName(){
        username.setText(user.getFirstName() + "  " + user.getLastName());
    }

    public void setProfileImage(){
        profile_avatar.setImage(new Image(user.getPicLoc()));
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
    public int numLikes(String postId) throws IOException {
        String response;
        URL url = new URL("http://localhost:8083/likers" + "/" + postId);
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
        String[] users = toStringArray(jsonObject);
        int ans = 0;
        for (String t: users) {
            JSONObject obj = new JSONObject(t);
            //Like l = new Like(obj.getString("userId"), obj.getString("postId"));
            ans ++;
        }
        return ans;
    }
    public static ArrayList<Like> Likelist(String postId) throws IOException{
        String response;
        URL url = new URL("http://localhost:8083/likers" + "/" + postId);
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
        String[] users = toStringArray(jsonObject);
        ArrayList<Like> likess = new ArrayList<>();
        for (String t: users) {
            JSONObject obj = new JSONObject(t);
            Like l = new Like(obj.getString("userId"), obj.getString("postId"));
            likess.add(l);
        }
        return likess;
    }
    public static ArrayList<Comment> Commentlist(String postId) throws IOException {
        String response;
        URL url = new URL("http://localhost:8083/Commenters" + "/" + postId);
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
        String[] users = toStringArray(jsonObject);
        ArrayList<Comment> commentss = new ArrayList<>();
        for (String t: users) {
            JSONObject obj = new JSONObject(t);
            Comment c = new Comment(obj.getString("commentUserId"), obj.getString("commentPostId"));
            commentss.add(c);
        }
        return commentss;
    }
    public int numComments(String postId) throws IOException {
        String response;
        URL url = new URL("http://localhost:8083/commenters" + "/" + postId);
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
        String[] users = toStringArray(jsonObject);
        int ans = 0;
        for (String t: users) {
            JSONObject obj = new JSONObject(t);
            //Like l = new Like(obj.getString("userId"), obj.getString("postId"));
            ans ++;
        }
        return ans;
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
