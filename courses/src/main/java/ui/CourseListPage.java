package com.onlinecourses.ui;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.onlinecourses.model.Course;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;

public class CourseListPage {

    public void show() {
        Stage stage = new Stage();

        List<Course> courses;
        try {
            ObjectMapper mapper = new ObjectMapper();
            courses = mapper.readValue(
                    new URL("http://localhost:8080/api/courses"),
                    new TypeReference<>() {}
            );
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        VBox listBox = new VBox(10);
        listBox.setPadding(new Insets(20));

        for (Course c : courses) {
            Button btn = new Button(c.getTitle() + " — " + c.getPrice() + " ₽");
            btn.setOnAction(e -> new CourseDetailPage().show(c.getId()));
            listBox.getChildren().add(btn);
        }

        stage.setScene(new Scene(new ScrollPane(listBox), 600, 400));
        stage.setTitle("Каталог курсов");
        stage.show();
    }
}
