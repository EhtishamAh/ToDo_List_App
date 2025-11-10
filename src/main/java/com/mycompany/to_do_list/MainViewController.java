package com.mycompany.to_do_list;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * This is the Controller class. It contains all the logic for the main app.
 * This directly implements OEL Task 3 (CRUD methods) and Task 4 (GUI logic).
 */
public class MainViewController implements Initializable {

    // --- FXML UI Elements ---
    // The @FXML tag links these Java variables to the FXML file
    @FXML private ListView<Task> taskListView;
    @FXML private TextField titleField;
    @FXML private TextArea descriptionArea;
    @FXML private ComboBox<Priority> priorityComboBox;
    @FXML private Button addButton;
    @FXML private Button updateButton;
    @FXML private Button deleteButton;
    @FXML private Button completeButton;

    // --- Data Storage ---
    // This is the main list that holds all our Task objects (OEL Task 2)
    private ObservableList<Task> tasks;
    private final String JSON_FILE_PATH = "tasks.json";
    private Gson gson;

    /**
     * This method is called automatically when the FXML file is loaded.
     * It's the perfect place to set up the application.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // We will add logic here in the next steps
        System.out.println("MainViewController is initialized!");
    }

    // --- FXML Button Handlers ---
    // These methods are linked by the "onAction" in the FXML file.
    // This is an example of Polymorphism (OEL Objective) as we
    // are providing implementations for the ActionEvent handler.
    
    @FXML
    private void handleAddTask() {
        System.out.println("Add button clicked!");
        // We will add logic here
    }

    @FXML
    private void handleUpdateTask() {
        System.out.println("Update button clicked!");
        // We will add logic here
    }

    @FXML
    private void handleDeleteTask() {
        System.out.println("Delete button clicked!");
        // We will add logic here
    }
    
    @FXML
    private void handleToggleComplete() {
        System.out.println("Toggle Complete button clicked!");
        // We will add logic here
    }

    
    // --- Data Persistence Methods ---
    // We will build these out to save and load our .json file
    
    private void saveTasksToFile() {
        System.out.println("Saving tasks...");
        // Logic to write 'tasks' list to JSON_FILE_PATH
    }
    
    private void loadTasksFromFile() {
        System.out.println("Loading tasks...");
        // Logic to read from JSON_FILE_PATH into 'tasks' list
    }
}