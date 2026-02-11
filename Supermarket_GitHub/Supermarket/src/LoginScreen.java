import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
    
public class LoginScreen extends Application {

    @Override       
    public void start(Stage primaryStage) {
        // Set the title of the application window
        primaryStage.setTitle("SuperMarket Management System");

        // Create a GridPane layout to organize the UI elements
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10, 10, 10, 10));
        grid.setVgap(5);
        grid.setHgap(5);

        // Create a label for the username field
        Label usernameLabel = new Label("Enter Username:");
        usernameLabel.setTextFill(Color.WHITE);
        GridPane.setConstraints(usernameLabel, 0, 0);

        // Create a text field for the username input
        TextField usernameField = new TextField();
        GridPane.setConstraints(usernameField, 1, 0);

        // Create a label for the password field
        Label passwordLabel = new Label("Enter Password:");
        passwordLabel.setTextFill(Color.WHITE);
        GridPane.setConstraints(passwordLabel, 0, 1);

        // Create a password field for the password input
        PasswordField passwordField = new PasswordField();
        GridPane.setConstraints(passwordField, 1, 1);

        // Create a login button
        Button loginButton = new Button("Login");
        loginButton.setTextFill(Color.BLUE);
        GridPane.setConstraints(loginButton, 1, 2);
        GridPane.setMargin(loginButton, new Insets(20, 40, 20, 30));

        // Add an action listener to the login button
        loginButton.setOnAction(event -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            // Check the entered username and password
            if (username.equals("admin") && password.equals("admin")) {
                // If the credentials are correct, start the controlPanel
                ControlPanel controlPanel = new ControlPanel();
                controlPanel.start(primaryStage);
            } else {
                // If the credentials are incorrect, print a message
                System.out.println("Invalid username or password");
            }
        });

    

        // Add all the UI elements to the GridPane
        grid.getChildren().addAll(usernameLabel, usernameField, passwordLabel, passwordField, loginButton);
        grid.setAlignment(Pos.CENTER);

        // Set the margins and background color of the GridPane
        GridPane.setMargin(grid, new Insets(80, 20, 20, 30));
        grid.setStyle("-fx-background-color: #764FFF;");

        // Create the scene and set it on the primary stage
        Scene scene = new Scene(grid, 500, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
