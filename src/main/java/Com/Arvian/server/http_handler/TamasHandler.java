package Com.Arvian.server.http_handler;

import Com.Arvian.server.controllers.UserController;
import Com.Arvian.server.jwt.JwtHandler;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import org.json.JSONObject;

import java.io.*;
import java.sql.SQLException;
import java.util.Date;

public class TamasHandler implements HttpHandler {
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
            case "GET"://put/tamasinfos
                if (splittedPath.length == 2) {
                    try {
                        response = userController.getTamasInfos();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                } else if (splittedPath.length == 3) {//Get/TamsInfo/user
                    String userId = splittedPath[2];
                    if(!userController.containUser(userId)) response = "No_User";
                    else {
                        try {
                            response = userController.getTamasInfoById(userId);
                            if (response == null) response = "No-TamsInfo";
                        } catch (SQLException e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    response = "invalid-voroodi";
                }
                break;
            case "POST":
                InputStream requestBody = exchange.getRequestBody();
                BufferedReader reader = new BufferedReader(new InputStreamReader(requestBody));
                StringBuilder body = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    body.append(line);
                }
                requestBody.close();
                String newTamasInfo = body.toString();
                JSONObject jsonObject = new JSONObject(newTamasInfo);
                try {
                    userController.createTamasInfo(jsonObject.getString("email"), jsonObject.getString("phoneNumber"), jsonObject.getString("PhoneType"));
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                response = "Done";
                break;
            //TODO : use tamasinfo Update in this part
            case "PUT": //put/TamsInfo/u....
                if (splittedPath.length != 3) {
                    response = "invalid-voroodi";
                } else if (!userController.containUser(splittedPath[2])) {
                    response = "user-not-found";
                } else if (!splittedPath[2].equals(JwtHandler.ExtractUserAuth.extract(exchange))) {
                    response = "permission-denied";
                } else {
                    requestBody = exchange.getRequestBody();
                    reader = new BufferedReader(new InputStreamReader(requestBody));
                    body = new StringBuilder();
                    while ((line = reader.readLine()) != null) {
                        body.append(line);
                    }
                    requestBody.close();
                    newTamasInfo = body.toString();
                    jsonObject = new JSONObject(newTamasInfo);
                    try {
                        userController.updateTamasInfo(jsonObject.getString("profLink"),jsonObject.getString("email"), jsonObject.getString("phoneNumber"), jsonObject.getString("PhoneType"),
                                jsonObject.getString("Address"), new Date(jsonObject.getLong("birthday")), jsonObject.getString("siasat"));
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    response = "Done";
                }
            case "DELETE":
                if (splittedPath.length != 3) {
                    if (splittedPath.length == 2) {
                        try {
                            userController.deleteTamasInfos();
                        } catch (SQLException e) {
                            e.printStackTrace();
                            throw new RuntimeException(e);
                        }
                        response = "Done";
                    } else response = "invalid-voroodi";
                } else if (!userController.containUser(splittedPath[2])) {
                    response = "user-not-found";
                } else if (!splittedPath[2].equals(JwtHandler.ExtractUserAuth.extract(exchange))) {
                    response = "permission-denied";
                } else {
                    try {
                        userController.deleteTamasInfo(splittedPath[2]);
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
