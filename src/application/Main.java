package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {

			FXMLLoader loader = new FXMLLoader(getClass().getResource("LoginPage.fxml"));

			Parent root = loader.load();
			Scene scene = new Scene(root);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setFullScreen(false);
			primaryStage.setTitle("THEASROS IMS");
			primaryStage.setScene(scene);
			primaryStage.setResizable(false);
			primaryStage.setWidth(1400);
			primaryStage.setHeight(800);

			Image icon = new Image("icon.png");

			primaryStage.getIcons().add(icon);

			primaryStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
}
