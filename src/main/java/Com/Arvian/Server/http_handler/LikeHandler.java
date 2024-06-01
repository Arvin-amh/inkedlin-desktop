package Com.Arvian.Server.http_handler;

import Com.Arvian.Server.controllers.LikeController;
import Com.Arvian.Server.jwt.JwtHandler;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.json.JSONObject;
import spark.Request;
import spark.Response;

import java.sql.SQLException;

public class LikeHandler {
    private final LikeController likeController;

    public LikeHandler() throws SQLException {
        likeController = new LikeController();
    }

    public Object handleGetLike(Request request, Response response) {
        try {
            return likeController.getLikes();
        } catch (Exception e) {
            response.status(500);
            return e.getMessage();
        }
    }

    public Object handleGetLikeByPostId(Request request, Response response) {
        String postId = request.params(":postId");
        try {
            response.body(likeController.getLikesByPostId(postId));
        } catch (Exception e) {
            response.status(400);
            response.body(e.getMessage());
            return response.body();
        }
        return response.body();
    }

    public Object handleGetLikeByUserId(Request request, Response response) {
        String userId = request.params(":username");
        try {
            response.body(likeController.getLikesByUserId(userId));
        } catch (Exception e) {
            response.status(400);
            response.body(e.getMessage());
            return response.body();
        }
        return response.body();
    }

    public Object handlePostLike(Request request, Response response) throws JsonProcessingException {
        String token = JwtHandler.getJwtTokenFromHeader(request.headers("Authorization"));

        String userId = JwtHandler.getSubjectFromJwt(token);
        String postId = request.params(":postId");

        try {
            likeController.createLike(userId, postId);
        } catch (Exception e) {
            response.status(400);
            response.body(e.getMessage());
            return response.body();
        }

        response.body("Like created successfully");
        return response.body();
    }

    public Object handlePostUnlike(Request request, Response response) {
        String token = JwtHandler.getJwtTokenFromHeader(request.headers("Authorization"));

        String userId = JwtHandler.getSubjectFromJwt(token);
        String postId = request.params(":postId");

        try {
            likeController.deleteLike(userId, postId);
        } catch (Exception e) {
            response.status(400);
            response.body(e.getMessage());
            return response.body();
        }

        response.body("Like deleted successfully");
        return response.body();
    }
}
