package Com.Arvian.server.http_handler;

import Com.Arvian.server.controllers.PostController;
import Com.Arvian.server.jwt.JwtHandler;
import org.json.JSONObject;
import spark.Request;
import spark.Response;

import java.sql.SQLException;

public class PostHandler {
    private final PostController postController;

    public PostHandler() throws SQLException {
        postController = new PostController();
    }

    public Object handleGetPosts(Request request, Response response) {
        try {
            return postController.getPosts();
        } catch (Exception e) {
            response.status(500);
            return e.getMessage();
        }
    }

    public Object handleGetPostById(Request request, Response response) {
        try {
            return postController.getPost(request.params(":postId"));
        } catch (Exception e) {
            response.status(500);
            return e.getMessage();
        }
    }

    public Object handleGetPostsByOwnerId(Request request, Response response) {
        try {
            return postController.getPostsByOwnerId(request.params(":username"));
        } catch (Exception e) {
            response.status(500);
            return e.getMessage();
        }
    }

    public Object handlePostPost(Request request, Response response) {
        String token = JwtHandler.getJwtTokenFromHeader(request.headers("Authorization"));

        JSONObject jsonObject = new JSONObject(request.body());
        String ownerId = JwtHandler.getSubjectFromJwt(token);
        String text = jsonObject.getString("text");

        try {
            postController.createPost(ownerId, text);
            response.status(201);
            return "Post created successfully";
        } catch (Exception e) {
            response.status(500);
            return e.getMessage();
        }
    }

    public Object handleDeletePostByPostId(Request request, Response response) {
        try {
            postController.deletePost(request.params(":postId"));
            response.status(200);
            return "Post deleted successfully";
        } catch (Exception e) {
            response.status(500);
            return e.getMessage();
        }
    }

    public Object handleDeletePost(Request request, Response response) {
        try {
            postController.deletePosts();
            response.status(200);
            return "Posts deleted successfully";
        } catch (Exception e) {
            response.status(500);
            return e.getMessage();
        }
    }
}