package application;

import java.util.Hashtable;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class Login extends SwitchScene {

	@FXML
	protected TextField usernameField;
	@FXML
	protected Text login_warningtxt;
	@FXML
	protected PasswordField passwordField;
	@FXML
	protected Button login_btn;

	private final Hashtable<String, String> user = new Hashtable<>();

	public Login() {
		user.put("1", "1");// to test
		user.put("admin", "admin123");
		user.put("Amjad", "2362772");
		user.put("Bachar", "2369627");
		user.put("Maeen", "2368478");
	}

	@FXML
	public void EmployeeLogin() {
		String usernameInput = usernameField.getText();
		String passwordInput = passwordField.getText();

		if (user.containsKey(usernameInput) && user.get(usernameInput).equals(passwordInput)) {
			currentUser = usernameInput;
			switchScene("MainPage.fxml", login_btn);
		} else {
			login_warningtxt.setVisible(true);
		}
	}
}
