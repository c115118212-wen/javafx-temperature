/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mis.javafx.temperature;

import java.net.URL;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AppTemperature extends Application {

    @Override
    public void start(Stage primaryStage) {
        GridPane grid = new GridPane();
        grid.setId("mainCard");
        grid.setPadding(new Insets(22));
        grid.setHgap(12);
        grid.setVgap(12);

        Label lblTitle = new Label("溫度換算小工具");
        lblTitle.setId("titleLabel");

        Label lblSubtitle = new Label("攝氏 (°C) 轉華氏 (°F) 與體感建議");
        lblSubtitle.setId("subtitleLabel");

        Label lblInput = new Label("攝氏溫度 (°C)：");
        lblInput.getStyleClass().add("input-label");

        TextField tfCelsius = new TextField();
        tfCelsius.setPromptText("輸入數字，例如 25");
        tfCelsius.getStyleClass().add("temp-field");

        Button btnConvert = new Button("換算");
        btnConvert.setId("convertButton");

        Label lblResult = new Label("尚未換算");
        lblResult.setId("resultBadge");

        grid.add(lblTitle, 0, 0, 2, 1);
        grid.add(lblSubtitle, 0, 1, 2, 1);
        grid.add(lblInput, 0, 2);
        grid.add(tfCelsius, 1, 2);
        grid.add(btnConvert, 1, 3);
        grid.add(lblResult, 0, 4, 2, 1);

        btnConvert.setOnAction(e -> {
            lblResult.getStyleClass().removeAll("temp-cold", "temp-comfort", "temp-hot", "temp-error");
            try {
                double c = Double.parseDouble(tfCelsius.getText().trim());
                Temperature temp = new Temperature();
                temp.setCelsius(c);

                double f = temp.toFahrenheit();
                String advice = temp.suggest();
                lblResult.setText(f + " °F，" + advice);

                if ("冷".equals(advice)) {
                    lblResult.getStyleClass().add("temp-cold");
                } else if ("舒適".equals(advice)) {
                    lblResult.getStyleClass().add("temp-comfort");
                } else {
                    lblResult.getStyleClass().add("temp-hot");
                }
            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入數字！");
                lblResult.getStyleClass().add("temp-error");
            }
        });

        Scene scene = new Scene(grid, 380, 250);
        URL cssUrl = getClass().getResource("/mis/javafx/temperature/style.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        primaryStage.setTitle("溫度換算小工具");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
