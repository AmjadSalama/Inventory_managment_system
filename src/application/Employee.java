package application;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Employee extends SwitchScene {

	private final StringProperty firstName;
	private final StringProperty lastName;
	private final StringProperty warehouse;
	private final StringProperty id;
	private final StringProperty role;
	private final StringProperty email;

	@FXML
	private TableView<Employee> employee_tbl;

	@FXML
	private TableColumn<Employee, String> emp_firstname;
	@FXML
	private TableColumn<Employee, String> emp_lastname;
	@FXML
	private TableColumn<Employee, String> emp_warehouse;
	@FXML
	private TableColumn<Employee, String> emp_id;
	@FXML
	private TableColumn<Employee, String> emp_role;
	@FXML
	private TableColumn<Employee, String> emp_email;

	private final ObservableList<Employee> employeeList = FXCollections.observableArrayList();

	public Employee() {
		this("", "", "", "", "", "");
	}

	public Employee(String firstName, String lastName, String warehouse, String id, String role, String email) {
		this.firstName = new SimpleStringProperty(firstName);
		this.lastName = new SimpleStringProperty(lastName);
		this.warehouse = new SimpleStringProperty(warehouse);
		this.id = new SimpleStringProperty(id);
		this.role = new SimpleStringProperty(role);
		this.email = new SimpleStringProperty(email);
	}

	public String getFirstName() {
		return firstName.get();
	}

	public String getLastName() {
		return lastName.get();
	}

	public String getWarehouse() {
		return warehouse.get();
	}

	public String getId() {
		return id.get();
	}

	public String getRole() {
		return role.get();
	}

	public String getEmail() {
		return email.get();
	}

	public StringProperty firstNameProperty() {
		return firstName;
	}

	public StringProperty lastNameProperty() {
		return lastName;
	}

	public StringProperty warehouseProperty() {
		return warehouse;
	}

	public StringProperty idProperty() {
		return id;
	}

	public StringProperty roleProperty() {
		return role;
	}

	public StringProperty emailProperty() {
		return email;
	}

	@FXML
	public void initialize() {
		emp_firstname.setCellValueFactory(new PropertyValueFactory<>("firstName"));
		emp_lastname.setCellValueFactory(new PropertyValueFactory<>("lastName"));
		emp_warehouse.setCellValueFactory(new PropertyValueFactory<>("warehouse"));
		emp_id.setCellValueFactory(new PropertyValueFactory<>("id"));
		emp_role.setCellValueFactory(new PropertyValueFactory<>("role"));
		emp_email.setCellValueFactory(new PropertyValueFactory<>("email"));

		loadCSV();
		user();

		if ("admin".equals(currentUser)) {
			TableEditable();
		}
	}

	private void loadCSV() {
		employeeList.clear();
		try (BufferedReader read = new BufferedReader(new FileReader("src\\employees.csv"))) {
			String line;
			read.readLine();
			while ((line = read.readLine()) != null) {
				String[] info = line.split(",");
				if (info.length >= 6) {
					employeeList.add(new Employee(info[0], info[1], info[2], info[3], info[4], info[5]));
				}
			}
			employee_tbl.setItems(employeeList);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void saveToCSV() {
		try (java.io.PrintWriter writer = new java.io.PrintWriter("src\\employees.csv")) {
			writer.println("FirstName,LastName,Warehouse,ID,Role,Email");
			for (Employee emp : employeeList) {
				String line = String.join(",", emp.getFirstName(), emp.getLastName(), emp.getWarehouse(), emp.getId(),
						emp.getRole(), emp.getEmail());
				writer.println(line);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void addEmployee() {
		try (java.io.FileWriter writer = new java.io.FileWriter("src\\employees.csv", true)) {
			writer.write("-,-,-,-,-,-\n");
			loadCSV();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	private void deleteEmployee() {
		Employee selected = employee_tbl.getSelectionModel().getSelectedItem();
		if (selected != null) {
			employeeList.remove(selected);
			saveToCSV();
		}
	}

	private void TableEditable() {
		employees_btn.setStyle("-fx-background-color: #001b30; -fx-text-fill: red;");
		employee_tbl.setEditable(true);
		addemp_btn.setVisible(true);
		delemp_btn.setVisible(true);

		emp_firstname.setCellFactory(TextFieldTableCell.forTableColumn());
		emp_lastname.setCellFactory(TextFieldTableCell.forTableColumn());
		emp_warehouse.setCellFactory(TextFieldTableCell.forTableColumn());
		emp_id.setCellFactory(TextFieldTableCell.forTableColumn());
		emp_role.setCellFactory(TextFieldTableCell.forTableColumn());
		emp_email.setCellFactory(TextFieldTableCell.forTableColumn());

		emp_firstname.setOnEditCommit(e -> {
			e.getRowValue().firstNameProperty().set(e.getNewValue());
			saveToCSV();
		});
		emp_lastname.setOnEditCommit(e -> {
			e.getRowValue().lastNameProperty().set(e.getNewValue());
			saveToCSV();
		});
		emp_warehouse.setOnEditCommit(e -> {
			e.getRowValue().warehouseProperty().set(e.getNewValue());
			saveToCSV();
		});
		emp_id.setOnEditCommit(e -> {
			e.getRowValue().idProperty().set(e.getNewValue());
			saveToCSV();
		});
		emp_role.setOnEditCommit(e -> {
			e.getRowValue().roleProperty().set(e.getNewValue());
			saveToCSV();
		});
		emp_email.setOnEditCommit(e -> {
			e.getRowValue().emailProperty().set(e.getNewValue());
			saveToCSV();
		});
	}
}