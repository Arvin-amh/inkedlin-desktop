package com.arvian.client;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

public class EditProfileController {

    @FXML
    private TextField Headline;

    @FXML
    private TextField additional_name;

    @FXML
    private MenuButton city;

    @FXML
    private MenuButton country;

    @FXML
    private Tab education_tab;

    @FXML
    private Tab expriences_tab;

    @FXML
    private TextField family_name;

    @FXML
    private Tab introduction_tab;

    @FXML
    private TextField job;

    @FXML
    private TextField name;

    @FXML
    private ImageView profile_image;

    @FXML
    private Button upload_profile;

}