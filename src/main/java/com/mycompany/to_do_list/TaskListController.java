package com.mycompany.to_do_list;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TaskListController implements Initializable {

    @FXML private ScrollPane scrollPane;
    @FXML private VBox cardContainer;
    @FXML private Button addTaskButton;
    @FXML private Button completeButton; // <-- This field links to your new button
    @FXML private Button deleteTaskButton;

    private ObservableList<Task> tasks;
    private Gson gson;
    private final String JSON_FILE_PATH = "tasks.json";
    
    // This will track which card is currently clicked
    private VBox selectedTaskCard = null;
    private TaskCardController selectedTaskController = null;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("TaskListController is initialized!");
        tasks = FXCollections.observableArrayList();
        gson = new Gson();
        loadTasksFromFile();
        populateCardContainer();
    }
    
    private void populateCardContainer() {
        cardContainer.getChildren().clear();
        for (Task task : tasks) {
            createAndAddTaskCard(task);
        }
    }
    
    private void createAndAddTaskCard(Task task) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/fxml/TaskCard.fxml"));
            VBox cardNode = loader.load();
            
            TaskCardController controller = loader.getController();
            controller.setData(task);
            
            // Store the controller so we can use it later
            cardNode.setUserData(controller);

            // Click handler for selection and editing
            cardNode.setOnMouseClicked(event -> {
                if (event.getButton().equals(MouseButton.PRIMARY) && event.getClickCount() == 2) {
                    handleUpdateTask(controller.getTask());
                } else if (event.getButton().equals(MouseButton.PRIMARY) && event.getClickCount() == 1) {
                    selectCard(cardNode, controller);
                }
            });
            
            cardContainer.getChildren().add(cardNode);
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Handles the logic for selecting a card.
     */
    private void selectCard(VBox cardNode, TaskCardController controller) {
        // De-select the old card
        if (selectedTaskCard != null) {
            selectedTaskCard.getStyleClass().remove("task-card-selected");
        }
        
        // Set the new card as selected
        selectedTaskCard = cardNode;
        selectedTaskController = controller;
        selectedTaskCard.getStyleClass().add("task-card-selected");
    }

    @FXML
    private void handleAddTask() {
        Task newTask = openTaskEditor(null);
        if (newTask != null) {
            tasks.add(newTask);
            createAndAddTaskCard(newTask);
            saveTasksToFile();
        }
    }
    
    private void handleUpdateTask(Task taskToUpdate) {
        Task updatedTask = openTaskEditor(taskToUpdate);
        if (updatedTask != null) {
            int index = tasks.indexOf(taskToUpdate);
            if (index != -1) {
                tasks.set(index, updatedTask);
                populateCardContainer(); // Redraw all cards
                saveTasksToFile();
            }
        }
    }

    /**
     * THIS IS THE LOGIC FOR YOUR "TOGGLE COMPLETE" BUTTON
     */
    @FXML
    private void handleMarkComplete() {
        if (selectedTaskCard == null) {
            System.out.println("No task selected to mark as complete.");
            return;
        }
        
        Task selectedTask = selectedTaskController.getTask();
        selectedTask.setDone(!selectedTask.isDone()); // Toggle status
        selectedTaskController.setData(selectedTask); // Refresh the card's UI
        saveTasksToFile(); // Save the change
    }

    /**
     * THIS IS THE LOGIC FOR YOUR "DELETE SELECTED" BUTTON
     */
    @FXML
    private void handleDeleteTask() {
        if (selectedTaskCard == null) {
            System.out.println("No task selected to delete.");
            return;
        }
        
        Task selectedTask = selectedTaskController.getTask();
        
        cardContainer.getChildren().remove(selectedTaskCard); // Remove from UI
        tasks.remove(selectedTask); // Remove from internal list
        saveTasksToFile(); // Save the change
        
        // Clear selection
        selectedTaskCard = null;
        selectedTaskController = null;
    }
    
    // Unchanged method
    private Task openTaskEditor(Task task) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/fxml/TaskEditor.fxml"));
            Parent root = loader.load();
            TaskEditorController editorController = loader.getController();
            editorController.setTask(task);
            Stage editorStage = new Stage();
            editorStage.setTitle(task == null ? "Add New Task" : "Edit Task"); // <-- FIXED
            editorStage.setScene(new Scene(root));
            editorStage.initModality(Modality.APPLICATION_MODAL);
            editorStage.showAndWait();
            return editorController.getResultTask();
        } catch (IOException e) { e.printStackTrace(); return null; }
    }

    // Unchanged method
    private void loadTasksFromFile() {
        File file = new File(JSON_FILE_PATH);
        if (file.exists() && file.length() > 0) { 
            try (FileReader reader = new FileReader(file)) {
                Type taskListType = new TypeToken<ArrayList<Task>>(){}.getType();
                List<Task> loadedTasks = gson.fromJson(reader, taskListType);
                if (loadedTasks != null) { tasks.addAll(loadedTasks); }
            } catch (IOException | com.google.gson.JsonSyntaxException e) {
                System.out.println("Error loading tasks: " + e.getMessage());
            }
        }
    }

    // Unchanged method
    private void saveTasksToFile() {
        try (Writer writer = new FileWriter(JSON_FILE_PATH)) {
            gson.toJson(tasks, writer);
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }
}