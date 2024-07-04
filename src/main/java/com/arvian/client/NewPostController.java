package com.arvian.client;
import com.arvian.client.Post;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.*;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

public class NewPostController implements Initializable {

    @FXML
    private TextArea text;

    @FXML
    private Label nameFamily;

    @FXML
    private ImageView user_picture;

    @FXML
    private Button back_button;

    @FXML
    private Button selectImage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.List;

public class NewPostController {
    @FXML
    private ImageView addImage;

    @FXML
    private Label imageName;

    @FXML
    private ImageView uploaded_image;
    private Label nameFamily;

    @FXML
    private Button post_button;

    private List<File> pictures;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Set user picture and name
        user_picture.setImage(new Image("file:src/main/resources/com/example/linkedin_client/pic/icons8-profile-96.png"));
        nameFamily.setText("Name FamilyName"); // Set the actual user name here

        pictures = new ArrayList<>();
    }

    @FXML
    private void handleBackButton(ActionEvent event) {
        // Implement navigation to the previous screen
    }

    @FXML
    private void handleSelectImage(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));
        List<File> selectedFiles = fileChooser.showOpenMultipleDialog(null);
        if (selectedFiles != null && !selectedFiles.isEmpty()) {
            pictures = selectedFiles;
            File file = selectedFiles.get(0);
            imageName.setText(file.getName());
            uploaded_image.setImage(new Image(file.toURI().toString()));
        }
    }

    @FXML
    private void handlePostButton(ActionEvent event) {
        if (!text.getText().trim().isEmpty()) {
            Post post = new Post("", "user_id", text.getText(), new Date(), new ArrayList<>());
            for (File picture : pictures) {
                post.getMediaPaths().add(picture.getPath());
            }

            try {
                String postId = savePost(post);
                if (!postId.equals("Connection failed")) {
                    savePictures(postId);
                    // Show success message
                } else {
                    // Show error message
                }
            } catch (IOException e) {
                e.printStackTrace();
                // Show error message
            }
        }
    }

    private String savePost(Post post) throws IOException {
        try {
            String response;
            URL url = new URL("http://localhost:8080/posts/" + post.getUserId());
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestProperty("Authorization", "Bearer " + "your_token_here");

            ObjectMapper objectMapper = new ObjectMapper();
            String json = objectMapper.writeValueAsString(post);

            byte[] postDataBytes = json.getBytes();

            con.setRequestMethod("POST");
            con.setDoOutput(true);
            con.getOutputStream().write(postDataBytes);

            Reader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder sb = new StringBuilder();
            for (int c; (c = in.read()) > 0; )
                sb.append((char) c);
            response = sb.toString();
            return response;
        } catch (ConnectException e) {
            e.printStackTrace();
            return "Connection failed";
        }
    }

    private void savePictures(String postId) throws IOException {
        for (int i = 0; i < pictures.size(); i++) {
            File file = pictures.get(i);
            try {
                URL url = new URL("http://localhost:8080/media/" + "user_id" + "/" + postId + "(" + i + ")" + "/png");
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setRequestProperty("Authorization", "Bearer " + "your_token_here");

                con.setRequestMethod("POST");
                con.setDoOutput(true);
                OutputStream outputStream = con.getOutputStream();
                Files.copy(file.toPath(), outputStream);
                outputStream.close();

                Reader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
                StringBuilder sb = new StringBuilder();
                for (int c; (c = in.read()) > 0; )
                    sb.append((char) c);
                String response = sb.toString();
                System.out.println(response);
            } catch (ConnectException e) {
                e.printStackTrace();
                System.out.println("Connection failed");
            }
    @FXML
    private ImageView uploaded_image;

    @FXML
    private ImageView userPic;
    List <File> imgs;
    public void SelectFile(ActionEvent event) {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("pictures", "*.png"));
        List<File> f = fc.showOpenMultipleDialog(null);
        if (f != null){
            String res = "";
            for (int i = 0; i < f.size(); i++) {
                File file = f.get(i);
                res += file.getName();

                if (i != f.size() - 1)
                    res += ", ";
            }
            imgs = f;
            //selectFileLabel.setText(res);
            imageName.setText(res);
        }
    }
}
