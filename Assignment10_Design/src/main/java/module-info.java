module org.example.assignment10_design {
    requires javafx.controls;
    requires javafx.fxml;


    exports part1;
    opens part1 to javafx.fxml;
}