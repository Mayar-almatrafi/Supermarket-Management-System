import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import javafx.scene.layout.GridPane;

import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import javafx.stage.Stage;

public class ControlPanel extends Application {

    // Declare static variables to store product objects
    static Grocery g1, g2;
    static ElectronicDevice e1, e2;
    static Grocery[] groceries = new Grocery[5];
    static ElectronicDevice[] electronicDevices = new ElectronicDevice[5];

    @Override
    public void start(Stage primaryStage) {
        // Set the title of the stage
        primaryStage.setTitle("Control Panel");

        TextArea text = new TextArea();
        // Create a GridPane to organize the UI elements
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10, 10, 10, 10));
        grid.setVgap(5);
        grid.setHgap(5);

        // Create a header label
        Label headerLabel = new Label("Control Panel");
        headerLabel.setAlignment(Pos.CENTER);
        headerLabel.setTextFill(Color.WHITE);
        headerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        GridPane.setConstraints(headerLabel, 0, 0);

        // Create labels and text fields for product name and price (Product 1)
        Label nameLabel = new Label("Product Name1:");
        nameLabel.setTextFill(Color.WHITE);
        GridPane.setConstraints(nameLabel, 0, 2);

        TextField nameField = new TextField();
        GridPane.setConstraints(nameField, 1, 2);

        Label priceLabel = new Label("Product Price1:");
        priceLabel.setTextFill(Color.WHITE);
        GridPane.setConstraints(priceLabel, 0, 3);

        TextField priceField = new TextField();
        GridPane.setConstraints(priceField, 1, 3);

        Label nameLabel2 = new Label("Product Name 2:");
        nameLabel2.setTextFill(Color.WHITE);
        GridPane.setConstraints(nameLabel2, 0, 4);

        TextField nameField2 = new TextField();
        GridPane.setConstraints(nameField2, 1, 4);

        Label priceLabel2 = new Label("Product Price 2:");
        priceLabel2.setTextFill(Color.WHITE);
        GridPane.setConstraints(priceLabel2, 0, 5);

        TextField priceField2 = new TextField();
        GridPane.setConstraints(priceField2, 1, 5);

        // Create an "printProducts" button
        Button printProducts = new Button("Print products");
        GridPane.setConstraints(printProducts, 0, 6);
        GridPane.setMargin(printProducts, new Insets(80, 20, 20, 30));

        // Create an "compareButton" button
        Button compareButton = new Button("Compare Products");
        GridPane.setConstraints(compareButton, 1, 6);
        GridPane.setMargin(compareButton, new Insets(80, 20, 20, 30));

        // Handle the "printProducts" button click
        printProducts.setOnAction(event -> {

            Sellable[] products = {g1, g2, e1, e2};

            // Generate a receipt
            Sellable[] all = new Sellable[products.length + groceries.length + electronicDevices.length];
            for (int i = 0; i < products.length; i++) {
                all[i] = products[i];
            }
            for (int i = 0; i < groceries.length; i++) {
                all[i + products.length] = groceries[i];
            }
            for (int i = 0; i < electronicDevices.length; i++) {
                all[i + products.length + groceries.length] = electronicDevices[i];
            }
            String result = printProducts(all);
            text.setText(result);
        });

        compareButton.setOnAction(event -> {

            try {
                //  compare two products
                Grocery grocery1 = new Grocery();
                grocery1.setName(nameField.getText());
                grocery1.price = Double.parseDouble(priceField.getText());
                Grocery grocery2 = new Grocery();
                grocery2.setName(nameField2.getText());
                grocery2.price = Double.parseDouble(priceField2.getText());
                // Compare two Grocery objects
                if (grocery1.equals(grocery2)) {
                    System.out.println("The two Grocery objects are equal.");
                    text.setText("The two Grocery objects are equal.");
                } else {
                    System.out.println("The two Grocery objects are not equal.");
                    text.setText("The two Grocery objects are not equal");
                }
            } catch (Exception ex) {
                System.out.println("error => " + ex.toString());
            }
        });

        text.setPrefHeight(500);

        GridPane.setConstraints(text, 2, 0);

        // Add all the UI elements to the GridPane
        grid.getChildren().addAll(headerLabel, nameLabel, nameField, priceLabel, priceField,
                nameLabel2, nameField2, priceLabel2, priceField2,
                compareButton, printProducts);

        // Set the alignment and background color of the GridPane
        grid.setAlignment(Pos.BASELINE_CENTER);

        VBox box = new VBox();
        box.getChildren().addAll(grid, text);
        VBox.setMargin(text, new Insets(0, 20, 20, 30));
        box.setStyle("-fx-background-color: #764FFF;");
        // Create and show the scene
        Scene scene = new Scene(box, 800, 800);
        primaryStage.setScene(scene);
        primaryStage.show();
        initialize();

    }

    public static void initialize() {
        // Create 2 Grocery objects
        g1 = new Grocery();
        g1.setName("Apples");
        g1.price = 2.99;
        g1.setCategory("Produce");
        g1.setQuantity(50);

        g2 = new Grocery();
        g2.setName("Bread");
        g2.price = 4.50;
        g2.setCategory("Bakery");
        g2.setQuantity(25);

        // Create 2 ElectronicDevice objects
        e1 = new ElectronicDevice();
        e1.setName("iPhone 12");
        e1.price = 799.99;
        e1.setModel("iPhone 12");
        e1.setBrand("Apple");

        e2 = new ElectronicDevice();
        e2.setName("Redme Note");
        e2.price = 999.99;
        e2.setModel("Note 12");
        e2.setBrand("Redme");

        try {
            readGroceriesFromFile(groceries);
            readElectronicDeviciesFromFile(electronicDevices);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // Compare two Grocery objects
        if (g1.equals(g2)) {
            System.out.println("The two Grocery objects are equal.");
        } else {
            System.out.println("The two Grocery objects are not equal.");
        }
        Sellable[] products = {g1, g2, e1, e2};
        // Display the details of all the objects
        displayAllProducts(products);
        displayAllProducts(groceries);
        displayAllProducts(electronicDevices);
    }

    public static void main(String[] args) {

        launch(args);
    }

    // This method reads grocery items from a file named "groceries.txt"
// and populates the provided Grocery[] array with the read data
    private static void readGroceriesFromFile(Grocery[] groceries) throws IOException {
        File file = new File("groceries.txt");
        try (Scanner scanner = new Scanner(file)) {
            // Iterate through the Grocery[] array
            for (int i = 0; i < groceries.length; i++) {
                // Check if there are any more lines to read
                if (!scanner.hasNext()) {
                    break;
                }
                // Read a line from the file        
                String line = scanner.nextLine();
                // Split the line into individual values
                String[] splittedLine = line.split(",");
                // Check if the split line has at least 4 parts (name, price, category, quantity)
                if (splittedLine.length >= 4) {
                    // Create a new Grocery object and set its properties
                    groceries[i] = new Grocery();
                    groceries[i].setName(splittedLine[0]);
                    groceries[i].price = Double.parseDouble(splittedLine[1]);
                    groceries[i].setCategory(splittedLine[2]);
                    groceries[i].setQuantity(Integer.parseInt(splittedLine[3]));
                }
            }
        }
    }

// This method reads electronic devices from a file named "electronicDevicies.txt"
// and populates the provided ElectronicDevice[] array with the read data
    private static void readElectronicDeviciesFromFile(ElectronicDevice[] electronicDevices) throws IOException {
        File file = new File("electronicDevicies.txt");
        try (Scanner scanner = new Scanner(file)) {
            // Iterate through the ElectronicDevice[] array
            for (int i = 0; i < electronicDevices.length; i++) {
                // Check if there are any more lines to read
                if (!scanner.hasNext()) {
                    break;
                }
                // Read a line from the file
                String line = scanner.nextLine();
                // Split the line into individual values
                String[] splittedLine = line.split(",");
                // Check if the split line has at least 4 parts (name, price, model, brand)
                if (splittedLine.length >= 4) {
                    // Create a new ElectronicDevice object and set its properties
                    electronicDevices[i] = new ElectronicDevice();
                    electronicDevices[i].setName(splittedLine[0]);
                    electronicDevices[i].price = Double.parseDouble(splittedLine[1]);
                    electronicDevices[i].setModel(splittedLine[2]);
                    electronicDevices[i].setBrand(splittedLine[3]);
                }
            }
        }
    }
// This method displays all the products (both groceries and electronic devices)

    private static void displayAllProducts(Sellable[] products) {
        for (Sellable product : products) {
            product.display();
            System.out.println();
        }
    }

// This method prints all the products (both groceries and electronic devices)
// and calculates the total value of all the products
    private static String printProducts(Sellable[] products) {
        String resultString = "";
        String groceryString = "--------- Grocery ---------\n";
        String electronicDeviceString = "--------- Electronic Device ---------\n";

        // Iterate through the products and append them to the appropriate string
        for (Sellable product : products) {
            if (product instanceof Grocery) {
                groceryString += product + "\n";
            } else {
                electronicDeviceString += product + "\n";
            }
        }

        // Add the section headers and dividers
        groceryString += "---------------------------\n";
        electronicDeviceString += "---------------------------\n";

        // Append the grocery and electronic device sections to the result string
        resultString += groceryString;
        resultString += electronicDeviceString;
        // Calculate and append the total value of all products
        resultString += "Total: $" + calculateTotalValue(products) + "\n";
        resultString += "---------------------------\n";
        return resultString;
    }

// This method calculates the total value of all the products
    private static double calculateTotalValue(Sellable[] products) {
        double totalValue = 0;
        for (Sellable product : products) {
            totalValue += product.getPrice();
        }
        return totalValue;
    }
}
