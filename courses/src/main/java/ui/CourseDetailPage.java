package com.onlinecourses.ui;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.onlinecourses.model.Course;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;

public class CourseDetailPage {

    public void show(Long id) {
        Stage stage = new Stage();

        Course course;
        try {
            ObjectMapper mapper = new ObjectMapper();
            course = mapper.readValue(
                    new URL("http://localhost:8080/api/courses/" + id),
                    Course.class
            );
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        Label title = new Label(course.getTitle());
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Label desc = new Label(course.getDescription());
        Label price = new Label("Цена: " + course.getPrice() + " ₽");

        VBox box = new VBox(10, title, desc, price);
        box.setPadding(new Insets(20));

        stage.setScene(new Scene(box, 600, 300));
        stage.setTitle("Информация о курсе");
        stage.show();
    }
}
