package com.arvian.client;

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
    private Label nameFamily;

    @FXML
    private Button post_button;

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
            imageName.setText(res);
        }
    }
}
