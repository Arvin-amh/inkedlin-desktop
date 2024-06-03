package Com.Arvian.Server.http_handler;

import Com.Arvian.Server.controllers.UserController;
import Com.Arvian.Server.jwt.JwtHandler;
import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LoginHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        UserController userController = null;
        try {
            userController = new UserController();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();
        String response = "";
        String[] splittedPath = path.split("/");
        switch (method) {
            case "GET":
                String userId = splittedPath[splittedPath.length - 2];
                String pass = splittedPath[splittedPath.length - 1];
                String result = null;
                try {
                    result = userController.getUserByIdAndPass(userId, pass);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                if (result == null) {
                    response = "userID or pass is incorrect";
                } else {
                    Headers headers = exchange.getResponseHeaders();
                    headers.add("JWT", userId + "!" + JwtHandler.JwtAuth.jws(userId));
                    response = "welcome to InkedLin";
                }
                break;
            default:
                break;
        }
        exchange.sendResponseHeaders(200, response.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}