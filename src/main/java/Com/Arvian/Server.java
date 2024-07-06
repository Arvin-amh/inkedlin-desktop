package Com.Arvian ;
import Com.Arvian.server.http_handler.*;
import Com.Arvian.server.models.Education;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Server {
    public static void main(String[] args) {
        try {
            Files.createDirectories(Paths.get("InkedLin/src/main/java/Com/Arvian/server/data"));
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
            server.createContext("/users", new UserHandler());
            server.createContext("/follows", new FollowHandler());
            server.createContext("/hashtag", new HashtagHandler());
            server.createContext("/like", new LikeHandler());
            server.createContext("/message", new MessageHandler());
            server.createContext("/login", new LoginHandler());
            server.createContext("/meet", new MeetHandler());
            server.createContext("/skills", new SkillsHandler());
            server.createContext("/posts", new PostHandler());
            server.createContext("/media", new MediaHandler());
            server.createContext("/comments", new CommentHandler());
            server.createContext("/tamas", new TamasHandler());
            server.createContext("/edu", new EducationHandler());
            server.createContext("/connect", new ConnectHandler());
            server.start();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}