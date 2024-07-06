package Com.Arvian.server.http_handler;

import Com.Arvian.server.controllers.ConnectController;
import Com.Arvian.server.controllers.FollowController;
import Com.Arvian.server.controllers.UserController;
import Com.Arvian.server.jwt.JwtHandler;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;

public class ConnectHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        ConnectController connectController = null;
        try {
            connectController = new ConnectController();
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
        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();
        String response = "A response for connects";
        String[] splittedPath = path.split("/");
        switch (method) {
            case "GET":
                if (splittedPath.length == 2) {
                    try {
                        response = connectController.getConnects();
                    } catch (SQLException e) {
                        e.printStackTrace();
                        throw new RuntimeException(e);
                    }
                } else {
                    if (splittedPath.length == 4 && splittedPath[2].equals("requesters")) {
                        try {
                            response = connectController.getRequesters(splittedPath[3]);
                        } catch (SQLException e) {
                            e.printStackTrace();
                            throw new RuntimeException(e);
                        }
                    } else if (splittedPath.length == 4 && splittedPath[2].equals("recievers")) {
                        try {
                            response = connectController.getReceivers(splittedPath[3]);
                        } catch (SQLException e) {
                            e.printStackTrace();
                            throw new RuntimeException(e);
                        }
                    } else {
                        response = "wrong-URL";
                    }
                }
                break;
            case "POST":
                if (splittedPath.length != 4) {
                    response = "invalid-voroodi";
                } else if (!userController.containUser(splittedPath[2]) || !userController.containUser(splittedPath[3])) {
                    response = "user-not-found";
                } else if (!splittedPath[2].equals(JwtHandler.ExtractUserAuth.extract(exchange))) {
                    response = "permission-denied";
                } else {
                    try {
                        connectController.saveConnect(splittedPath[2], splittedPath[3]);
                    } catch (SQLException e) {
                        e.printStackTrace();
                        throw new RuntimeException(e);
                    }
                    response = "Done";
                }
                break;
            case "DELETE":
                if (splittedPath.length != 4) {
                    if (splittedPath.length == 2) {
                        try {
                            connectController.deleteConnects();
                        } catch (SQLException e) {
                            e.printStackTrace();
                            throw new RuntimeException(e);
                        }
                        response = "Done";
                    } else response = "invalid-voroodi";
                } else if (!userController.containUser(splittedPath[2]) || !userController.containUser(splittedPath[3])
                        || !connectController.checkConnect(splittedPath[2], splittedPath[3])) {
                    response = "request is invalid!";
                } else if (!splittedPath[2].equals(JwtHandler.ExtractUserAuth.extract(exchange))) {
                    response = "permission-denied";
                } else {
                    try {
                        connectController.deleteConnect(splittedPath[2], splittedPath[3]);
                    } catch (SQLException e) {
                        e.printStackTrace();
                        throw new RuntimeException(e);
                    }
                    response = "Done";
                }
                break;
        }
        exchange.sendResponseHeaders(200, response.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}
