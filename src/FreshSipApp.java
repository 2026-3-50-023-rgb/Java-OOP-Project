package com.freshsip;

import java.io.IOException;
import java.util.ArrayList;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FreshSipApp extends Application {

    private JuiceShop shop = new JuiceShop();
    private ArrayList<OrderItem> cart = new ArrayList<>();
    private OrderService orderService = new OrderService();
    private FileManager fileManager = new FileManager();

    @Override
    public void start(Stage stage) {

        Label title = new Label("FreshSip");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        Label subtitle = new Label("Fresh juice, made to order");

        ComboBox<Juice> juiceBox = new ComboBox<>();
        juiceBox.getItems().addAll(shop.getJuices());
        juiceBox.setPromptText("Select Juice");
        juiceBox.setMaxWidth(Double.MAX_VALUE);

        Spinner<Integer> quantitySpinner = new Spinner<>(1, 20, 1);

        Button addButton = new Button("Add to Order");
        Button clearButton = new Button("Clear Order");

        TextArea cartArea = new TextArea();
        cartArea.setEditable(false);

        Label totalLabel = new Label("Total: Tk 0.00");
        totalLabel.setStyle("-fx-font-weight: bold;");

        TextField nameField = new TextField();
        nameField.setPromptText("Your Name");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");

        Button placeButton = new Button("Place Order");
        Button historyButton = new Button("View Order History");

        addButton.setOnAction(e -> {
            try {
                OrderItem item = new OrderItem(juiceBox.getValue(), quantitySpinner.getValue());
                cart.add(item);

                cartArea.appendText(item + "\n");
                totalLabel.setText("Total: " + Juice.formatMoney(cartTotal()));

            } catch (InvalidOrderException ex) {
                showError(ex.getMessage());
            }
        });

        clearButton.setOnAction(e -> {
            cart.clear();
            cartArea.clear();
            totalLabel.setText("Total: Tk 0.00");
        });

        placeButton.setOnAction(e -> {
            try {
                double total = orderService.placeOrder(
                        nameField.getText(), phoneField.getText(), cart);

                showMessage("Order placed!\nTotal: " + Juice.formatMoney(total)
                        + "\nOrder saved to orders.txt");

                nameField.clear();
                phoneField.clear();
                cartArea.clear();
                totalLabel.setText("Total: Tk 0.00");

            } catch (InvalidOrderException ex) {
                showError(ex.getMessage());
            } catch (IOException ex) {
                showError("Could not save order to orders.txt.");
            }
        });

        historyButton.setOnAction(e -> {
            try {
                TextArea historyArea = new TextArea(fileManager.readOrders());
                historyArea.setEditable(false);

                Stage historyStage = new Stage();
                historyStage.setTitle("Order History");
                historyStage.setScene(new Scene(historyArea, 400, 400));
                historyStage.show();

            } catch (IOException ex) {
                showError("Could not read orders.txt.");
            }
        });

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(
                title,
                subtitle,
                juiceBox,
                new Label("Quantity (1-20):"),
                quantitySpinner,
                addButton,
                cartArea,
                totalLabel,
                clearButton,
                nameField,
                phoneField,
                placeButton,
                historyButton
        );

        stage.setTitle("FreshSip Juice Shop");
        stage.setScene(new Scene(root, 450, 650));
        stage.show();
    }

    private double cartTotal() {
        double total = 0;
        for (OrderItem item : cart) {
            total = total + item.getSubtotal();
        }
        return total;
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("FreshSip");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
