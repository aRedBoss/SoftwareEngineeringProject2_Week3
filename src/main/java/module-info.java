module org.example.softwareengineeringproject2_week3 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.softwareengineeringproject2_week3 to javafx.fxml;
    exports org.example.softwareengineeringproject2_week3;
}