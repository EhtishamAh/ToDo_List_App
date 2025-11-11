package com.mycompany.to_do_list;

/**
 * The main data model for a single TODO task.
 * This is the "Object" in our OOP design (OEL Task 2).
 */
public class Task {

    private String title;
    private String description;
    private Priority priority;
    private boolean isDone;

    // This "no-arg" constructor is VITAL for the JSON library (Gson) to work
    public Task() {
    }
    
    // This is our main constructor for making new tasks
    public Task(String title, String description, Priority priority) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.isDone = false; // Tasks are always "not done" when created
    }

    // --- Getters and Setters ---
    // These methods allow us to read and change the task's properties
    
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setDone(boolean isDone) {
        this.isDone = isDone;
    }
    
    /**
     * This will be used to display the task in our
     * JavaFX ListView. It's a simple, readable format.
     * @return 
     */
    @Override
    public String toString() {
        // Example: "[HIGH] Finish OEL Report"
        return "[" + this.priority + "] " + this.title;
    }
}