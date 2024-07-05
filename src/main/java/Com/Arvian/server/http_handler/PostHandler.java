package Com.Arvian.server.http_handler ;
import Com.Arvian.server.controllers.PostController;
import Com.Arvian.server.jwt.JwtHandler;
import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import org.json.JSONObject;
import org.json.*;

import java.io.*;
import java.sql.SQLException;
import java.sql.Date;

public class PostHandler implements HttpHandler {
    int cnt = 0;
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        PostController postController = null;
        try {
            postController = new PostController();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();
        String response = "";
        String[] splittedPath = path.split("/");
        switch (method) {
            // ip:port/posts/
            case "POST":
                if (splittedPath.length == 3) {
//                    if (!splittedPath[2].equals(JwtHandler.ExtractUserAuth.extract(exchange))) {
//                        response = "permission-denied";
//                        break;
//                    }

                    InputStream requestBody = exchange.getRequestBody();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(requestBody));
                    StringBuilder body = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        body.append(line);
                    }
                    requestBody.close();

                    // Process the user creation based on the request body
                    String newPost = body.toString();
                    JSONObject jsonObject = new JSONObject(newPost);
                    String post_id = "";
                    try {
                        System.out.println("ownerId: " + jsonObject.getString("ownerId"));
                        System.out.println("text: " + jsonObject.getString("text"));
                        System.out.println("likesCount: " + jsonObject.getInt("likesCount"));
                        System.out.println("sharesCount: " + jsonObject.getInt("sharesCount"));
                        System.out.println("commentsCount: " + jsonObject.getInt("commentsCount"));
                        System.out.println("postPicLoc: " + jsonObject.getString("postPicLoc"));

                        post_id = postController.createPost(jsonObject.getString("ownerId"), jsonObject.getString("text"), jsonObject.getInt("likesCount"), jsonObject.getInt("sharesCount"), jsonObject.getInt("commentsCount"), jsonObject.getString("postPicLoc"));
                    } catch (SQLException e) {
                        System.out.println("SQLException occurred: " + e.getMessage());
                    } catch (JSONException e) {
                        System.out.println("JSONException occurred: " + e.getMessage());
                    } catch (NullPointerException e) {
                        System.out.println("NullPointerException occurred: " + e.getMessage());
                    }

                    response = post_id;
                    System.out.println("Post created with id: " + post_id);
                }
                else
                    response = "unknown request";
                break;
            case "GET":
                if (splittedPath.length == 2) {
                    try {
                        response = postController.getPosts();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
                else if (splittedPath.length == 3) {
                    String postId = splittedPath[splittedPath.length - 1];
                    try {
                        response = postController.getPost(postId);
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
                else
                    response = "alo!";
                break;
            case "DELETE":
                if (splittedPath.length == 2) {
                    try {
                        postController.deletePosts();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    response = "all posts deleted";
                }
                else
                    response = "alo!";
                break;
            default:
                response = "unknown-request";
                break;
        }
        exchange.sendResponseHeaders(200, response.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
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