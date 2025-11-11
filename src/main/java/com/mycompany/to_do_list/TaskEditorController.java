package com.mycompany.to_do_list;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class TaskEditorController implements Initializable {

    @FXML private Label editorTitleLabel;
    @FXML private TextField titleField;
    @FXML private TextArea descriptionArea;
    @FXML private ComboBox<Priority> priorityComboBox;
    @FXML private TextField categoryField; // <-- NEW
    @FXML private Button saveButton;
    @FXML private Button cancelButton;

    private Task currentTask;
    private Task resultTask = null;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("TaskEditorController is initialized!");
        priorityComboBox.getItems().setAll(Priority.values());
        priorityComboBox.setValue(Priority.MEDIUM);
    }

    public void setTask(Task task) {
        this.currentTask = task;

        if (task == null) {
            editorTitleLabel.setText("Add New Task");
            clearFields();
        } else {
            editorTitleLabel.setText("Edit Task");
            titleField.setText(task.getTitle());
            descriptionArea.setText(task.getDescription());
            priorityComboBox.setValue(task.getPriority());
            categoryField.setText(task.getCategory()); // <-- NEW
        }
    }
    
    public Task getResultTask() {
        return resultTask;
    }

    @FXML
    private void handleSaveTask(ActionEvent event) {
        String title = titleField.getText();
        String description = descriptionArea.getText();
        Priority priority = priorityComboBox.getValue();
        String category = categoryField.getText();

        if (title == null || title.trim().isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        // --- THIS IS THE UPDATED LOGIC ---
        if (this.currentTask == null) {
            // We are in "Add" mode, so create a new task
            this.resultTask = new Task(title, description, priority, category);
        } else {
            // We are in "Edit" mode, so update the existing task
            this.currentTask.setTitle(title);
            this.currentTask.setDescription(description);
            this.currentTask.setPriority(priority);
            this.currentTask.setCategory(category);
            this.resultTask = this.currentTask; // Return the updated task
        }
        
        closeWindow(event);
    }

    @FXML
    private void handleCancel(ActionEvent event) {
        this.resultTask = null;
        closeWindow(event);
    }

    private void clearFields() {
        titleField.setText("");
        descriptionArea.setText("");
        categoryField.setText(""); // <-- NEW
        priorityComboBox.setValue(Priority.MEDIUM);
    }

    private void closeWindow(ActionEvent event) {
        Node source = (Node) event.getSource();
        Stage stage = (Stage) source.getScene().getWindow();
        stage.close();
    }
}