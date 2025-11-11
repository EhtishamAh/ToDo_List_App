package com.mycompany.to_do_list;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;

public class TaskListController implements Initializable {

    @FXML private ListView<Task> taskListView;
    @FXML private Button addTaskButton;
    @FXML private Button deleteTaskButton;

    // This will hold all our tasks
    private ObservableList<Task> tasks;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("TaskListController is initialized!");
        // We will add logic here to load data
    }    

    @FXML
    private void handleAddTask() {
        System.out.println("Add Task button clicked!");
        // We will add logic here to open Screen 2
    }

    @FXML
    private void handleDeleteTask() {
        System.out.println("Delete Task button clicked!");
        // We will add logic here to delete a task
    }
}