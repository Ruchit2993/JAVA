import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ResumeUI extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Online Resume Builder");

        // Form fields
        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");

        TextArea skillsArea = new TextArea();
        skillsArea.setPromptText("Skills (comma-separated)");

        Button generateButton = new Button("Generate Resume");
        generateButton.setOnAction(e -> {
            String name = nameField.getText();
            String email = emailField.getText();
            String phone = phoneField.getText();
            String skills = skillsArea.getText();

            ResumeGenerator.generateResume(name, email, phone, skills);
        });

        VBox layout = new VBox(10, nameField, emailField, phoneField, skillsArea, generateButton);
        Scene scene = new Scene(layout, 400, 300);

        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
