package com.mycompany.to_do_list;

public class Task {

    private String title;
    private String description;
    private Priority priority;
    private String category; // <-- NEW FIELD
    private boolean isDone;

    // No-arg constructor for Gson
    public Task() {
    }
    
    // Updated constructor
    public Task(String title, String description, Priority priority, String category) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.category = category; // <-- NEW
        this.isDone = false;
    }

    // --- Getters and Setters ---
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public boolean isDone() { return isDone; }
    public void setDone(boolean isDone) { this.isDone = isDone; }
    
    // --- NEW Getter/Setter for Category ---
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    /**
     * UPDATED toString()
     * This now shows the category and priority in the main list.
     * Example: "[SCHOOL] Finish OEL [HIGH]"
     */
    @Override
    public String toString() {
        String catStr = (category != null && !category.isEmpty()) 
                      ? "[" + category.toUpperCase() + "] " 
                      : "";
        return catStr + this.title + " [" + this.priority + "]";
    }
}