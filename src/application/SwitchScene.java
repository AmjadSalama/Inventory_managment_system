package application;

import java.io.IOException;
import java.util.Optional;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class SwitchScene {
	public static String currentUser = "";

	@FXML
	protected Button dashboard_btn, addemp_btn, employees_btn, delemp_btn, products_btn, logout_btn, settings_btn,
			exit_btn;
	@FXML
	protected Text user;

	@FXML
	public void handleSaveAction(ActionEvent event) {
		Button source = (Button) event.getSource();

		if (source == products_btn) {
			switchScene("ProductsPage.fxml", source);
		} else if (source == employees_btn) {
			switchScene("EmployeePage.fxml", source);
		} else if (source == dashboard_btn) {
			switchScene("MainPage.fxml", source);
		} else if (source == logout_btn) {
			ExitLogout(event, "Are you sure you want to logout?", "Logout Confirmation",
					() -> switchScene("LoginPage.fxml", source));
		} else if (source == exit_btn) {
			ExitLogout(event, "Are you sure you want to exit?", "Exit Confirmation", Platform::exit);
		}
	}

	public void switchScene(String fxmlFile, Button button) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
			Parent root = loader.load();

			Stage stage = (Stage) button.getScene().getWindow();
			stage.setScene(new Scene(root, 1400, 800));
			stage.setResizable(false);
			stage.setTitle("THEASROS IMS");
			stage.show();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void user() {
		user.setText(currentUser);
	}

	public void ExitLogout(ActionEvent event, String ask, String title, Runnable action) {
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(ask);
		ButtonType yesButton = new ButtonType("Yes");
		ButtonType noButton = new ButtonType("No");
		alert.getButtonTypes().setAll(yesButton, noButton);

		Optional<ButtonType> result = alert.showAndWait();
		if (result.isPresent() && result.get() == yesButton) {
			action.run();

		}
	}
}
