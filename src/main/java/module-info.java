module com.mycompany.to_do_list {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson; // <-- ADD THIS LINE

    opens com.mycompany.to_do_list to javafx.fxml, com.google.gson;
    exports com.mycompany.to_do_list;
}
