module com.example.final_projectemoti_ai_emotional_face {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.final_projectemoti_ai_emotional_face to javafx.fxml;
    exports com.example.final_projectemoti_ai_emotional_face;
}