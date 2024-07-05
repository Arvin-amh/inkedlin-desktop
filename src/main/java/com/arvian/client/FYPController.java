package com.arvian.client;

import com.almasb.fxgl.entity.action.Action;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ResourceBundle;

public class FYPController implements Initializable {
    private VBox postVbox;
    private static ArrayList<Post> posts;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        postVbox = new VBox();
        posts = new ArrayList<>();
        try {
            posts = getAllPosts();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        int all = 0;
        for (int i = posts.size() - 1; i >= 0; i--) {
            if (all == 10) break;
            Post tmp = posts.get(i);
            try {
                if (IsFollowing(HelloApplication.mainUser.getId(), tmp.getOwnerId()) || HelloApplication.mainUser.getId().equals(tmp.getOwnerId())
                        || isLikedByFollowing(HelloApplication.mainUser.getId(), tmp.getPostId())) {
                    postVbox.getChildren().add(new PostBox(tmp));
                    all++;
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static ArrayList<Post> getAllPosts() throws IOException {
        ArrayList<Post> res = new ArrayList<>();
        try {
            URL url = new URL("http://localhost:8083/posts");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            int responseCode = con.getResponseCode();
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder response1 = new StringBuilder();
            String inputline;
            while ((inputline = in.readLine()) != null) {
                response1.append(inputline);
            }
            in.close();
            String response = response1.toString();
            System.out.println("Received posts JSON: " + response);
            if (response.isEmpty() || response.equals("[]")) {
                return res;
            }
            JSONArray obj = new JSONArray(response);
            String[] postss = toStringArray(obj);
            for (String t : postss) {
                JSONObject jsonObject = new JSONObject(t);
                Post pst = new Post(jsonObject.getString("postId"), jsonObject.getString("ownerId"),
                        jsonObject.getString("text"), jsonObject.getInt("likesCount"), jsonObject.getInt("commentsCount"),
                        jsonObject.getInt("sharesCount"), jsonObject.getInt("viewsCount"), jsonObject.getString("postPicLoc"));
                res.add(pst);
            }
        } catch (ConnectException e) {
            System.out.println("Connection failed: " + e.getMessage());
        } catch (JSONException e) {
            System.err.println("JSON parsing error: " + e.getMessage());
        }
        return res;
    }

    public static String[] toStringArray(JSONArray array) {
        if (array == null) return new String[0];

        String[] arr = new String[array.length()];
        for (int i = 0; i < arr.length; i++)
            arr[i] = array.optString(i);
        return arr;
    }

    public static User getUser(String id) throws IOException {
        User user = new User("", "", "", "", "", "");
        try {
            URL url = new URL("http://localhost:8083/users/" + id);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            int responseCode = con.getResponseCode();
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder response1 = new StringBuilder();
            String inputline;
            while ((inputline = in.readLine()) != null) {
                response1.append(inputline);
            }
            in.close();
            String response = response1.toString();
            System.out.println("Received user JSON: " + response);
            if (response.isEmpty() || response.equals("{}")) {
                return user;
            }
            JSONObject obj = new JSONObject(response);
            user = new User(obj.getString("id"), obj.getString("pass"),
                    obj.getString("firstName"), obj.getString("lastName"),
                    obj.getString("additionalName"), obj.getString("header"));
        } catch (ConnectException e) {
            System.out.println("Connection failed: " + e.getMessage());
        } catch (JSONException e) {
            System.err.println("JSON parsing error: " + e.getMessage());
        }
        return user;
    }

    public static boolean IsFollowing(String user1, String user2) throws IOException {
        try {
            URL url = new URL("http://localhost:8080/followings/" + user1);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            int responseCode = con.getResponseCode();
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder response1 = new StringBuilder();
            String inputline;
            while ((inputline = in.readLine()) != null) {
                response1.append(inputline);
            }
            in.close();
            String response = response1.toString();
            System.out.println("Received following JSON: " + response);
            if (response.isEmpty() || response.equals("[]")) {
                return false;
            }
            JSONArray jsonObject = new JSONArray(response);
            String[] arr = toStringArray(jsonObject);
            for (String s : arr) {
                JSONObject obj = new JSONObject(s);
                Follow f = new Follow(obj.getString("follower"), obj.getString("followed"));
                if (f.getFollower().equals(user1) && f.getFollowed().equals(user2))
                    return true;
            }
        } catch (ConnectException e) {
            System.out.println("Connection failed: " + e.getMessage());
        } catch (JSONException e) {
            System.err.println("JSON parsing error: " + e.getMessage());
        }
        return false;
    }

    public static boolean isLikedByFollowing(String user1, String p) throws IOException {
        HashMap<String, String> followings = new HashMap<>();
        try {
            URL url = new URL("http://localhost:8083/follows/followings/" + user1);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            int responseCode = con.getResponseCode();
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder response1 = new StringBuilder();
            String inputline;
            while ((inputline = in.readLine()) != null) {
                response1.append(inputline);
            }
            in.close();
            String response = response1.toString();
            System.out.println("Received followings JSON: " + response);
            if (response.isEmpty() || response.equals("[]")) {
                return false;
            }
            JSONArray jsonObject = new JSONArray(response);
            String[] arr = toStringArray(jsonObject);
            for (String s : arr) {
                JSONObject obj = new JSONObject(s);
                Follow f = new Follow(obj.getString("follower"), obj.getString("followed"));
                followings.put(f.getFollower(), f.getFollowed());
            }
            ArrayList<Like> likeThisPost = Likelist(p);
            for (Like i : likeThisPost) {
                if (followings.containsKey(i.getUserId()))
                    return true;
            }
        } catch (ConnectException e) {
            System.out.println("Connection failed: " + e.getMessage());
        } catch (JSONException e) {
            System.err.println("JSON parsing error: " + e.getMessage());
        }
        return false;
    }

    public static ArrayList<Like> Likelist(String postId) throws IOException {
        ArrayList<Like> likess = new ArrayList<>();
        try {
            URL url = new URL("http://localhost:8083/likers/" + postId);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            int responseCode = con.getResponseCode();
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder response1 = new StringBuilder();
            String inputline;
            while ((inputline = in.readLine()) != null) {
                response1.append(inputline);
            }
            in.close();
            String response = response1.toString();
            System.out.println("Received likers JSON: " + response);
            if (response.isEmpty() || response.equals("[]")) {
                return likess;
            }
            JSONArray jsonObject = new JSONArray(response);
            String[] users = toStringArray(jsonObject);
            for (String t : users) {
                JSONObject obj = new JSONObject(t);
                Like l = new Like(obj.getString("userId"), obj.getString("postId"));
                likess.add(l);
            }
        } catch (ConnectException e) {
            System.out.println("Connection failed: " + e.getMessage());
        } catch (JSONException e) {
            System.err.println("JSON parsing error: " + e.getMessage());
        }
        return likess;
    }

    public void setNewPost_button(ActionEvent actionEvent) {
        System.out.println("New Post");
        try {
            HelloApplication m = new HelloApplication();
            m.updateScene("NewPost");
        } catch (ConnectException e) {
            System.out.println("Connection failed: " + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
