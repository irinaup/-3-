package com.onlinecourses.ui;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainUI extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        new HomePage().show();
    }

    public static void main(String[] args) {
        launch();
    }
}
