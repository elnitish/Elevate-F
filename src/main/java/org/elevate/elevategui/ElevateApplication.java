package org.elevate.elevategui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ElevateApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
//        FXMLLoader fxmlLoader = new FXMLLoader(ElevateApplication.class.getResource("fxml/auth/LoginScene.fxml"));
//        FXMLLoader fxmlLoader = new FXMLLoader(ElevateApplication.class.getResource("fxml/fna/FnaMainScene.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(ElevateApplication.class.getResource("fxml/insc/InscScene.fxml"));
//        FXMLLoader fxmlLoader = new FXMLLoader(ElevateApplication.class.getResource("fxml/dashboard/DashboardScene.fxml"));
//        FXMLLoader fxmlLoader = new FXMLLoader(ElevateApplication.class.getResource("fxml/insc/ProductManagementScene" +
//                ".fxml"));
//
//        FXMLLoader fxmlLoader = new  FXMLLoader(ElevateApplication.class.getResource("fxml/insc/CreateProductScene.fxml"));
//
//        FXMLLoader fxmlLoader = new  FXMLLoader(ElevateApplication.class.getResource("fxml/insc" +
//                "/CategoryManagementService" +
//                ".fxml"));


        Scene scene = new Scene(fxmlLoader.load());
        stage.setMaximized(true);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
