module org.example._50zo {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.almasb.fxgl.all;

    opens org.example.Model to javafx.fxml;
    exports org.example.Model;
    exports org.example.Controller;
    opens org.example.Controller to javafx.fxml;
}