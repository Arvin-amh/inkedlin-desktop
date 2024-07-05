package com.arvian.client;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private static Stage stge;
    private static Scene LogIn, SignUp;
    public static User mainUser = new User("Arvian@gamil.com","Kharvian", "43", "Kharvian");
    public static String token = System.getenv().getOrDefault("INKEDLIN_CLIENT_TOKEN", "");
    @Override
    public void start(Stage stage) throws IOException {
        stge = stage;
        stage.setResizable(false);
        LogIn = new Scene((new FXMLLoader(HelloApplication.class.getResource("login.fxml"))).load());
        //SignUp = new Scene((new FXMLLoader(HelloApplication.class.getResource("signup.fxml"))).load());
        stage.setTitle("InkedLin");
        stge.setScene(LogIn);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
    public void updateScene(String s) throws IOException {
        switch (s) {
            case "Login":
                stge.setScene(LogIn);
                break;
            case "SignUp":
                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("signup.fxml"))).load()));
                break;
            case "Profile":
                 stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("profile.fxml"))).load()));
                 break;
            case "EditProfile":
                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("editProfile.fxml"))).load()));
                break;
            case "Search":
                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("search.fxml"))).load()));
                break;
            case "NewPost":
                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("NewPost.fxml"))).load()));
                break;
//            case "Timeline":
//                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("Timeline.fxml"))).load()));
//                break;
//            case "Post":
//                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("Post.fxml"))).load()));
//                break;
//            case "Search":
//                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("Search.fxml"))).load()));
//                break;
//            case "Direct":
//                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("Direct.fxml"))).load()));
//                break;
//            case "EditProf":
//                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("EditProf.fxml"))).load()));
//                break;
//            case "UserView":
//                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("UserView.fxml"))).load()));
//                break;
//            case "Postview":
//                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("PostView.fxml"))).load()));
//                break;
//            case "DirectView":
//                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("DirectView.fxml"))).load()));
//                break;
//            case "TrendPage":
//                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("TrendPage.fxml"))).load()));
//                break;
            case "fyp":
                stge.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("fyp.fxml"))).load()));
                break;
        }
    }
}