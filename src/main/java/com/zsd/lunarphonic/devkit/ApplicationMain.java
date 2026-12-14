package com.zsd.lunarphonic.devkit;

import atlantafx.base.theme.PrimerDark;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.image.Image;

import java.io.IOException;

public class ApplicationMain extends Application {
    public static Stage stage;

    public static void loadScene(String name, int width, int height) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource(name + ".fxml"));
            Scene scene = new Scene(fxmlLoader.load(), width, height);
            stage.setTitle("LunarPhonic DevKit");
            stage.getIcons().add(new Image(Main.class.getResourceAsStream("Logo - Devkit.png")));
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.err.println("Failed to load UI fxml '" + name + ".fxml'.\n" + e.toString());
            System.exit(1);
        }
    }

    @Override
    public void start(Stage stage) {
        Application.setUserAgentStylesheet(new PrimerDark().getUserAgentStylesheet());
        ApplicationMain.stage = stage;
        loadScene("main", 1280, 720);
    }

    public static void main(String[] args) {
        launch();
    }
}