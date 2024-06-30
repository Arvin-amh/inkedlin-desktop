package Com.Arvian.inkedlin_fe;

import Com.Arvian.server.models.User;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private static Stage stge;
    private static Scene LogIn;
    private static Scene SignIn;
    private static User mainUser = new User("Arvian@gamil.com","Kharvian", "Arvian", "Kharvian");

    @Override
    public void start(Stage stage) throws IOException {
        stge = stage;
        stage.setResizable(false);
        LogIn = new Scene((new FXMLLoader(HelloApplication.class.getResource("login.fxml"))).load());
        SignIn = new Scene((new FXMLLoader(HelloApplication.class.getResource("Signin.fxml"))).load());
        stage.setTitle("InkedLin");
        stge.setScene(LogIn);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    public void updateScene(String s){
        switch (s){
            case "Login":
                stg.setScene(LogIn);
                break;
            case "SignIn":
                stg.setScene(SignIn);
                break;
            case "Timeline":
                stg.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("Timeline.fxml"))).load()));

                case "Post":
            stg.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("tweet.fxml"))).load()));
        else if (x == 6)
            stg.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("search.fxml"))).load()));
        else if (x == 7)
            stg.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("direct.fxml"))).load()));
        else if (x == 8)
            stg.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("edit_profile.fxml"))).load()));
        else if (x == 9)
            stg.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("UserView.fxml"))).load()));
        else if (x == 10)
            stg.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("TweetView.fxml"))).load()));
        else if (x == 11)
            stg.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("DirectView.fxml"))).load()));
        else if (x == 12)
            stg.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("trendPage.fxml"))).load()));
            case "FUP":
                stg.setScene(new Scene((new FXMLLoader(HelloApplication.class.getResource("FUP.fxml"))).load()));
        }
}