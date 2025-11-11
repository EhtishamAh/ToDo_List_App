package com.mycompany.to_do_list;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class TaskEditorController implements Initializable {

    @FXML private Label editorTitleLabel;
    @FXML private TextField titleField;
    @FXML private TextArea descriptionArea;
    @FXML private ComboBox<Priority> priorityComboBox;
    @FXML private Button saveButton;
    @FXML private Button cancelButton;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("TaskEditorController is initialized!");
        // We will add logic here to setup the form
    }    

    @FXML
    private void handleSaveTask() {
        System.out.println("Save button clicked!");
        // We will add logic here to save the task
    }

    @FXML
    private void handleCancel() {
        System.out.println("Cancel button clicked!");
        // We will add logic here to close this window
    }
}