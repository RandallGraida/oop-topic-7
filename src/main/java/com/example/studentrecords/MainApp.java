package com.example.studentrecords;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("/com/example/studentrecords/main.fxml"));
        Scene scene = new Scene(loader.load(), 820, 520);
        scene.getStylesheets().add(MainApp.class.getResource("/com/example/studentrecords/application.css").toExternalForm());

        stage.setTitle("Student Management System");
        stage.setMinWidth(760);
        stage.setMinHeight(480);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
