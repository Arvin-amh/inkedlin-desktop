package Com.Arvian.Server.http_handler;
import Com.Arvian.Server.controllers.LikeController;
import Com.Arvian.Server.controllers.PostController;
import Com.Arvian.Server.controllers.UserController;
import Com.Arvian.Server.jwt.JwtHandler;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;

public class LikeHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        LikeController likeController = null;
        try {
            likeController = new LikeController();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        UserController userController = null;
        try {
            userController = new UserController();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        PostController postController = null;
        try {
            postController = new PostController();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();
        String response = "A response for likes";
        String[] splittedPath = path.split("/");
        switch (method) {
            case "GET":
                if (splittedPath.length == 2) {
                    try {
                        response = likeController.getLikes();
                    } catch (SQLException e) {
                        e.printStackTrace();
                        throw new RuntimeException(e);
                    }
                } else {
                    if (splittedPath.length == 4 && splittedPath[2].equals("likers")) {
                        try {
                            response = likeController.getLikesByPostId(splittedPath[3]);
                        } catch (SQLException e) {
                            e.printStackTrace();
                            throw new RuntimeException(e);
                        }
                    } else if (splittedPath.length == 4 && splittedPath[2].equals("likings")) {
                        try {
                            response = likeController.getLikesByUserId(splittedPath[3]);
                        } catch (SQLException e) {
                            e.printStackTrace();
                            throw new RuntimeException(e);
                        }
                    } else {
                        response = "wrong-URL";
                    }
                }
                break;
            case "POST": // POST ip:port/like/userID/postID
                if (splittedPath.length != 4) {
                    response = "invalid-voroodi";
                } else if (!userController.containUser(splittedPath[2])) {
                    response = "user-not-found";
                } else if (!splittedPath[2].equals(JwtHandler.ExtractUserAuth.extract(exchange))) {
                    response = "permission-denied";
                } else {
                    try {
                        likeController.createLike(splittedPath[2], splittedPath[3]);
                    } catch (SQLException e) {
                        e.printStackTrace();
                        throw new RuntimeException(e);
                    }
                    response = "Done!";
                }
                break;
            case "DELETE":
                if (splittedPath.length != 4) {
                    if (splittedPath.length == 2) {
                        try {
                            likeController.deleteLikes();
                        } catch (SQLException e) {
                            e.printStackTrace();
                            throw new RuntimeException(e);
                        }
                        response = "Done!";
                    } else response = "invalid-voroodi";
                } else {
                    try {
                        if (!userController.containUser(splittedPath[2]) || postController.getPost(splittedPath[3]) == null) {
                            response = "user-not-found";
                        } else if (!splittedPath[2].equals(JwtHandler.ExtractUserAuth.extract(exchange))) {
                            response = "permission-denied";
                        } else {
                            try {
                                likeController.deleteLike(splittedPath[2], splittedPath[3]);
                            } catch (SQLException e) {
                                e.printStackTrace();
                                throw new RuntimeException(e);
                            }
                            response = "Done!";
                        }
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
                break;
        }
        exchange.sendResponseHeaders(200, response.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}