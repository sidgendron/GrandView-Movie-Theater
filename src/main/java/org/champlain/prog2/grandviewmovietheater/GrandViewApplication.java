package org.champlain.prog2.grandviewmovietheater;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.champlain.prog2.grandviewmovietheater.Helpers.ImportHelper;

import java.io.IOException;

public class GrandViewApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        ImportHelper.createMovieList();
        FXMLLoader fxmlLoader = new FXMLLoader(GrandViewApplication.class.getResource("loginmanager.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("GrandView Movie Theater");
        stage.setScene(scene);
        stage.show();
    }
}
