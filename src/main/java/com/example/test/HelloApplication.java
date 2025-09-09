package com.example.test;

import Log.AppLogger;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.logging.Logger;
import java.util.logging.Level;

public class HelloApplication extends Application {
    private static final Logger logger = AppLogger.getLogger();
    @Override
    public void start(Stage stage) throws IOException {
        logger.info("Запуск застосунку.");
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("window.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 640, 400);
            stage.setTitle("Home Electronics!");
            scene.getStylesheets().add("style.css");
            stage.setScene(scene);
            stage.show();
            MyController controller = fxmlLoader.getController();
            stage.setOnCloseRequest(event -> {
                controller.saveToDatabase();
                logger.info("Закриття застосунку.");
            });
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час запуску застосунку", e);
        }

    }


    public static void main(String[] args) {
        launch();
    }
}