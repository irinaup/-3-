package com.onlinecourses.ui;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AdminPanel {

    public void show() {
        Stage stage = new Stage();

        VBox box = new VBox(
                new Label("Управление курсами"),
                new Label("Управление пользователями"),
                new Label("Модерация отзывов"),
                new Label("Аналитика")
        );

        stage.setScene(new Scene(box, 600, 400));
        stage.setTitle("Admin Panel");
        stage.show();
    }
}
