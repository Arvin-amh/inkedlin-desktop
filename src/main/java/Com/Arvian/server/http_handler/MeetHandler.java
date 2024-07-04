package Com.Arvian.server.http_handler;

import Com.Arvian.server.controllers.UserController;
import Com.Arvian.server.jwt.JwtHandler;
import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;

public class MeetHandler implements HttpHandler {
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
        String response = "A response for meet";
        String[] splittedPath = path.split("/");
        switch (method) {
            case "GET":
                String user = splittedPath[splittedPath.length - 2];
                String pass = splittedPath[splittedPath.length - 1];
                String result = null;
                try {
                    result = userController.getUserByIdAndPass(user, pass);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                if (result == null) {
                    response = "username or pass is wrong!";
                } else {
                    //Headers headers = exchange.getResponseHeaders();
                    //headers.add("JWT", user + "!" + JwtHandler.JwtAuth.jws(pass));
                    response = "welcome";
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
