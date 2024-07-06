package com.arvian.client;

import com.almasb.fxgl.entity.action.Action;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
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
    @FXML
    private VBox postVbox;
    @FXML
    private ScrollPane postScrollPane;
    private static ArrayList<Post> posts;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
//        postVbox.setSpacing(50);
//        postScrollPane.setContent(postVbox);
//        postVbox.setStyle("-fx-background-color: #000066;");
//        postScrollPane.setStyle("-fx-border-color: #192841;" + "-fx-background: #192841;" + "track-background-color: #192841;" + "-fx-focus-color: transparent;" + "-fx-faint-focus-color: transparent;");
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
            URL url = new URL("http://localhost:8080/posts");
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
            System.out.println("JSONArray: " + obj.toString()); // Print JSONArray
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
            System.err.println("JSON parsing error: + getAllPost" + e.getMessage());
        }
        return res;
    }

    public static User getUser(String id) throws IOException {
        User user = new User("", "", "", "", "", "");
        try {
            URL url = new URL("http://localhost:8080/users/" + id);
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
            System.err.println("JSON parsing error: get user" + e.getMessage());
        }
        return user;
    }

    public static boolean IsFollowing(String user1, String user2) throws IOException {
        try {
            URL url = new URL("http://localhost:8080/follows/followings/" + user1);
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
            System.err.println("JSON parsing error: Is Following" + e.getMessage());
        }
        return false;
    }

    public static boolean isLikedByFollowing(String user1, String p) throws IOException {
        HashMap<String, String> followings = new HashMap<>();
        try {
            URL url = new URL("http://localhost:8080/follows/followings/" + user1);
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
            System.err.println("JSON parsing error: is isLikedByFollowing " + e.getMessage());
        }
        return false;
    }

    public static ArrayList<Like> Likelist(String postId) throws IOException {
        ArrayList<Like> likes = new ArrayList<>();
        HttpURLConnection con = null;
        BufferedReader in = null;

        try {
            URL url = new URL("http://localhost:8080/likes/likers/" + postId);
            con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            int responseCode = con.getResponseCode();
            if (responseCode != 200) {
                throw new IOException("Failed to get likers: HTTP error code: " + responseCode);
            }

            in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder responseBuilder = new StringBuilder();
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                responseBuilder.append(inputLine);
            }
            String response = responseBuilder.toString();
            System.out.println("Received likers JSON: " + response);

            if (response.isEmpty() || response.equals("[]")) {
                return likes;
            }

            JSONArray jsonArray = new JSONArray(response);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                Like like = new Like(obj.getString("userId"), obj.getString("postId"));
                likes.add(like);
            }
        } catch (ConnectException e) {
            System.err.println("Connection failed: " + e.getMessage());
        } catch (JSONException e) {

            System.err.println("JSON parsing error: Like List" + e.getMessage());
        } catch (IOException e) {
            System.err.println("IO error: " + e.getMessage());
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e) {
                    System.err.println("Failed to close BufferedReader: " + e.getMessage());
                }
            }
            if (con != null) {
                con.disconnect();
            }
        }
        return likes;
    }

    public static String[] toStringArray(JSONArray array) {
        if(array == null)
            return new String[0];

        String[] arr = new String[array.length()];
        for(int i = 0; i < arr.length; i++)
            arr[i] = array.optString(i);
        return arr;
    }

    public void setNewPost_button(ActionEvent actionEvent) {
        try {
            HelloApplication m = new HelloApplication();
            m.updateScene("NewPost");
        } catch (ConnectException e) {
            System.out.println("Connection failed: " + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void setEditProfile_button(ActionEvent actionEvent) {
        try {
            HelloApplication m = new HelloApplication();
            m.updateScene("EditProfile");
        } catch (ConnectException e) {
            System.out.println("Connection failed: " + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void setLogout_button(ActionEvent actionEvent) {
        try {
            HelloApplication m = new HelloApplication();
            m.updateScene("Login");
        } catch (ConnectException e) {
            System.out.println("Connection failed: " + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
