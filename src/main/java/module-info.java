module com.mycompany.to_do_list {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.to_do_list to javafx.fxml;
    exports com.mycompany.to_do_list;
}
