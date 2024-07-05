package Com.Arvian.server.http_handler;

import Com.Arvian.server.controllers.CommentController;
import Com.Arvian.server.controllers.LikeController;
import Com.Arvian.server.controllers.PostController;
import Com.Arvian.server.controllers.UserController;
import Com.Arvian.server.jwt.JwtHandler;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;

public class CommentHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        CommentController commentController = null;
        try {
            commentController = new CommentController();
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
        String response = "A response for comments";
        String[] splittedPath = path.split("/");
        switch (method) {
            case "GET":
                if (splittedPath.length == 2) {
                    try {
                        response = commentController.getComments();
                    } catch (SQLException e) {
                        e.printStackTrace();
                        throw new RuntimeException(e);
                    }
                } else {
                    if (splittedPath.length == 4 && splittedPath[2].equals("commenters")) {
                        try {
                            response = commentController.getCommentsByPostId(splittedPath[3]);
                        } catch (SQLException e) {
                            e.printStackTrace();
                            throw new RuntimeException(e);
                        }
                    } else if (splittedPath.length == 4 && splittedPath[2].equals("comments")) {
                        try {
                            response = commentController.getCommentsByUserId(splittedPath[3]);
                        } catch (SQLException e) {
                            e.printStackTrace();
                            throw new RuntimeException(e);
                        }
                    } else {
                        response = "wrong-URL";
                    }
                }
                break;
            case "POST": // POST ip:port/comments/userID/postID/commentID/comment
                if (splittedPath.length != 6) {
                    response = "invalid-voroodi";
                } else if (!userController.containUser(splittedPath[2])) {
                    response = "user-not-found";
                } else if (!splittedPath[2].equals(JwtHandler.ExtractUserAuth.extract(exchange))) {
                    response = "permission-denied";
                } else {
                    try {
                        commentController.createComment(splittedPath[4], splittedPath[2], splittedPath[3], splittedPath[5]);
                    } catch (SQLException e) {
                        e.printStackTrace();
                        throw new RuntimeException(e);
                    }
                    response = "Done!";
                }
                break;
            case "DELETE":// POST ip:port/comment/userID/commentID
                if (splittedPath.length != 4) {
                    if (splittedPath.length == 2) {
                        try {
                            commentController.deleteComments();
                        } catch (SQLException e) {
                            e.printStackTrace();
                            throw new RuntimeException(e);
                        }
                        response = "Done!";
                    } else response = "invalid-voroodi";
                } else {
                    try {
                        if (!userController.containUser(splittedPath[2]) || commentController.getComment(splittedPath[3]) == null) {
                            response = "user-not-found";
                        } else if (!splittedPath[2].equals(JwtHandler.ExtractUserAuth.extract(exchange))) {
                            response = "permission-denied";
                        } else {
                            try {
                                commentController.deleteComment(splittedPath[3]);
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
