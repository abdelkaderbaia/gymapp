package com.gym;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.gym.util.DbUtil;


import java.io.IOException;


public class App extends Application {
@Override
public void start(Stage stage) throws IOException {
DbUtil.initDatabase(); // ينشئ/يفعّل قاعدة البيانات من schema.sql
Parent root = FXMLLoader.load(getClass().getResource("/main_view.fxml"));
Scene scene = new Scene(root);
scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
stage.setTitle("Gym Manager - JavaFX");
stage.setScene(scene);
stage.setResizable(false);
stage.show();
}


public static void main(String[] args) {
launch();
}
}