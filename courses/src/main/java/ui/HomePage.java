package com.onlinecourses.ui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HomePage {

    public void show() {
        Stage stage = new Stage();

        Label title = new Label("Online Courses Platform");
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");

        Button browse = new Button("Каталог курсов");
        browse.setOnAction(e -> new CourseListPage().show());

        VBox box = new VBox(15, title, browse);
        box.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(box, 600, 400));
        stage.setTitle("Главная страница");
        stage.show();
    }
}
