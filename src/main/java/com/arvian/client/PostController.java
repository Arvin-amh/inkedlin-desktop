package com.arvian.client;

import javafx.event.ActionEvent;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.List;

public class PostController {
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
        }
    }
}
