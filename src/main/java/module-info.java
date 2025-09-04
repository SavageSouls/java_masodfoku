module com.example.masodfokufeladat {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.masodfokufeladat to javafx.fxml;
    exports com.example.masodfokufeladat;
}