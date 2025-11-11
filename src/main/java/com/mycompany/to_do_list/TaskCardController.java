package com.mycompany.to_do_list;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class TaskCardController {

    @FXML private VBox cardRoot;
    @FXML private Label statusLabel; // <-- NEW
    @FXML private Label categoryLabel;
    @FXML private Label titleLabel;
    @FXML private Label descriptionLabel;

    private Task task;

    public void setData(Task task) {
        this.task = task;
        
        categoryLabel.setText(task.getCategory().toUpperCase());
        titleLabel.setText(task.getTitle());
        descriptionLabel.setText(task.getDescription());
        
        // --- NEW LOGIC FOR STATUS ---
        
        // 1. Remove all old styles first to prevent conflicts
        cardRoot.getStyleClass().removeAll("priority-high", "priority-medium", "priority-low", "task-card-complete");
        statusLabel.getStyleClass().removeAll("status-complete", "status-incomplete");

        // 2. Set the text and styles based on the task's 'isDone' status
        if (task.isDone()) {
            statusLabel.setText("COMPLETED");
            statusLabel.getStyleClass().add("status-complete");
            cardRoot.getStyleClass().add("task-card-complete");
        } else {
            statusLabel.setText("INCOMPLETE");
            statusLabel.getStyleClass().add("status-incomplete");
            // No need to add a style for incomplete, it's the default
        }

        // 3. Add the priority border style
        switch (task.getPriority()) {
            case HIGH:
                cardRoot.getStyleClass().add("priority-high");
                break;
            case MEDIUM:
                cardRoot.getStyleClass().add("priority-medium");
                break;
            case LOW:
                cardRoot.getStyleClass().add("priority-low");
                break;
        }
    }
    
    public VBox getCardRoot() {
        return cardRoot;
    }
    
    public Task getTask() {
        return task;
    }
}