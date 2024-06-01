package Com.Arvian.Server;
import Com.Arvian.Server.http_handler.HashtagHandler;
import Com.Arvian.Server.http_handler.*;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.sql.SQLException;

import static spark.Spark.*;

public class Server {

    private static final SecretKey SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private static final long EXPIRATION_TIME = 3600000; // 1 hour
    public static void main(String[] args) {
        HashtagHandler hashtagHandler;
        LoginHandler loginHandler;
        PostHandler postHandler;
        UserHandler userHandler;

        try {
            hashtagHandler = new HashtagHandler();
            loginHandler = new LoginHandler();
            postHandler = new PostHandler();
            userHandler = new UserHandler();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        // Initialize the Spark server
        port(8080); // Set your desired port number


        get("/api/posts", postHandler::handleGetPosts);
        get("/api/posts/:postId", postHandler::handleGetPostById);
        get("/api/users/:username/posts", postHandler::handleGetPostsByOwnerId);
        post("/api/posts", postHandler::handlePostPost);
        delete("/api/posts/:postId", postHandler::handleDeletePostByPostId);
        delete("/api/posts", postHandler::handleDeletePost);

        post("/api/login", loginHandler::handlePostLogin);

        get("/api/hashtags/:hashtag", hashtagHandler::handleGetHashtag);

        // Add the notFound route to handle unmatched paths
        notFound((request, response) -> {
            response.status(404);
            return "Not found";
        });
    }
}