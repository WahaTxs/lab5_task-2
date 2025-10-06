/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab5_2;

import java.util.HashMap;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author 2472608
 */
public class Lab5_2 extends Application{
     private final HashMap<String, Double> priceMap = new HashMap<>();
    private final Label subtotalLabel = new Label("Subtotal: $0.00");
    private final Label taxLabel = new Label("Tax (10%): $0.00");
    private final Label tipLabel = new Label("Tip: $0.00");
    private final Label totalLabel = new Label("Total: $0.00");
    private double subtotal = 0.0;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
        
    }

    @Override
    public void start(Stage stage) {
         initializePriceMap();


        stage.setTitle("Resto de la Geek");


        Label beverageLabel = new Label("Beverage");
        ComboBox<String> beverageComboBox = new ComboBox();
        beverageComboBox.getItems().addAll("Coffee", "Tea");


        Label appetizerLabel = new Label("Appetizer");
        ComboBox<String> appetizerComboBox = new ComboBox();
        appetizerComboBox.getItems().addAll("Bread", "Soup");


        Label mainLabel = new Label("Main Course");
        ComboBox<String> mainComboBox = new ComboBox();
        mainComboBox.getItems().addAll("Steak", "Grilled chicken");


        Label dessertLabel = new Label("Dessert");
        ComboBox<String> dessertComboBox = new ComboBox();
        dessertComboBox.getItems().addAll("Cream pie", "Apple pie");
        VBox beverageBox = new VBox(5, beverageLabel, beverageComboBox);
        VBox appetizerBox = new VBox(5, appetizerLabel, appetizerComboBox);
        VBox mainBox = new VBox(5, mainLabel, mainComboBox);
        VBox dessertBox = new VBox(5, dessertLabel, dessertComboBox);


        Slider tipSlider = new Slider(0, 20, 0);
        tipSlider.setShowTickLabels(true);
        tipSlider.setShowTickMarks(true);
        tipSlider.setMajorTickUnit(5);
        tipSlider.setBlockIncrement(1);


        HBox menuBox = new HBox(20, beverageBox, appetizerBox, mainBox, dessertBox);
        menuBox.setAlignment(Pos.CENTER);


        VBox billBox = new VBox(10, subtotalLabel, taxLabel, tipLabel, totalLabel);
        billBox.setPadding(new javafx.geometry.Insets(10));
        billBox.setStyle("-fx-border-color: gray; -fx-border-width: 1;");
        billBox.setAlignment(Pos.CENTER_LEFT);


        beverageComboBox.setOnAction(e -> addItem(beverageComboBox.getValue()));
        appetizerComboBox.setOnAction(e -> addItem(appetizerComboBox.getValue()));
        mainComboBox.setOnAction(e -> addItem(mainComboBox.getValue()));
        dessertComboBox.setOnAction(e -> addItem(dessertComboBox.getValue()));


        Button clearButton = new Button("Clear Bill");
        clearButton.setOnAction(e -> {
            subtotal = 0;
            beverageComboBox.setValue(null);
            appetizerComboBox.setValue(null);
            mainComboBox.setValue(null);
            dessertComboBox.setValue(null);
            tipSlider.setValue(0);
            updateLabels(0);
        });


        Label tipPercentLabel = new Label("Tip: 0%");
        tipSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            tipPercentLabel.setText(String.format("Tip: %.0f%%", newVal.doubleValue()));
            updateLabels(newVal.doubleValue());
        });


        VBox root = new VBox(20,
                new Label("Select Menu Items:"),
                menuBox,
                tipPercentLabel,
                tipSlider,
                billBox,
                clearButton
        );
        root.setAlignment(Pos.CENTER);
        root.setPadding(new javafx.geometry.Insets(10));


        Scene scene = new Scene(root, 440, 400);
        stage.setScene(scene);
        stage.show();


    }


    private void initializePriceMap() {
        priceMap.put("Coffee", 2.50);
        priceMap.put("Tea", 1.00);


        priceMap.put("Bread", 4.00);
        priceMap.put("Soup", 13.00);


        priceMap.put("Steak", 550.0);
        priceMap.put("Grilled Chicken", 5.00);
        priceMap.put("cream pie", 5.00);
        priceMap.put("apple pie", 4.00);
    }


    private void addItem(String itemName) {
        if (itemName != null && priceMap.containsKey(itemName)) {
            subtotal += priceMap.get(itemName);
            updateLabels(0);
        }
    }


    private void updateLabels(double tipPercent) {
        double tax = subtotal * 0.10;
        double tip = subtotal * (tipPercent / 100);
        double total = subtotal + tax + tip;


        subtotalLabel.setText(String.format("Subtotal: $%.2f", subtotal));
        taxLabel.setText(String.format("Tax (10%%): $%.2f", tax));
        tipLabel.setText(String.format("Tip: $%.2f", tip));
        totalLabel.setText(String.format("Total: $%.2f", total));
    }
       
    
}


    
    

