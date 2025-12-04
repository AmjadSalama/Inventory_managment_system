package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class Product extends SwitchScene {

	private String code;
	private String name;
	private int quantity;
	private double price;
	private String warehouse;
	private String description;

	@FXML
	protected TextField Pcode_fld, Pname_fld, Pqty_fld, Pprice_fld, Pwhouse_fld, Pdscrp_fld, PEchange_fld, PEcode_fld,
			PRcode_fld;
	@FXML
	protected Text newEdit_txt;
	@FXML
	protected Button PAdd_btn, fifo_btn;
	@FXML
	protected ComboBox<String> PEselect;
	@FXML
	protected TableView<Product> Products_tbl;
	@FXML
	protected TableColumn<Product, String> pdct_code;
	@FXML
	protected TableColumn<Product, String> pdct_name;
	@FXML
	protected TableColumn<Product, Integer> pdct_quantity;
	@FXML
	protected TableColumn<Product, Double> pdct_price;
	@FXML
	protected TableColumn<Product, String> pdct_warehouse;
	@FXML
	protected TableColumn<Product, String> pdct_description;

	private static final Queue<Product> productQueue = new LinkedList<>();

	public Product() {
	}

	public Product(String code, String name, int quantity, double price, String warehouse, String description) {
		this.code = code;
		this.name = name;
		this.quantity = quantity;
		this.price = price;
		this.warehouse = warehouse;
		this.description = description;
	}

	public String getCode() {
		return code;
	}

	public String getName() {
		return name;
	}

	public int getQuantity() {
		return quantity;
	}

	public double getPrice() {
		return price;
	}

	public String getWarehouse() {
		return warehouse;
	}

	public String getDescription() {
		return description;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void setWarehouse(String warehouse) {
		this.warehouse = warehouse;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public static int getProductQueueSize() {
		return productQueue.size();
	}

	public static Queue<Product> getProductQueue() {
		return productQueue;
	}

	@FXML
	public void initialize() {
		pdct_code.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("code"));
		pdct_name.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("name"));
		pdct_quantity.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("quantity"));
		pdct_price.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("price"));
		pdct_warehouse.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("warehouse"));
		pdct_description.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("description"));

		PEselect.getItems().addAll("CODE", "NAME", "QUANTITY", "PRICE", "WAREHOUSE", "DESCRIPTION");
		PEselect.getSelectionModel().selectFirst();

		refreshTable();
		user();
	}

	@FXML
	private void select() {
		String selected = PEselect.getValue();
		if (selected != null) {
			selected = PEselect.getValue().toLowerCase();
		}
		newEdit_txt.setText("New " + selected + " :");

	}

	@FXML
	private void addProduct() {
		try {
			String code = Pcode_fld.getText();
			String name = Pname_fld.getText();
			int quantity = Integer.parseInt(Pqty_fld.getText());
			double price = Double.parseDouble(Pprice_fld.getText());
			String warehouse = Pwhouse_fld.getText();
			String description = Pdscrp_fld.getText();

			for (Product existingProduct : productQueue) {
				if (existingProduct.getCode().equalsIgnoreCase(code)) {
					alert("Duplicate Code", "A product with this code already exists!");
					return;
				}
			}

			Product newProduct = new Product(code, name, quantity, price, warehouse, description);
			productQueue.offer(newProduct);
			refreshTable();
			clearAddFields();

		} catch (Exception e) {
			alert("Error", "Invalid input!");
		}
	}

	@FXML
	private void editProduct() {
		String targetCode = PEcode_fld.getText();
		String selectedField = PEselect.getValue();
		String newValue = PEchange_fld.getText();

		if (targetCode == null || selectedField == null || newValue == null || targetCode.isEmpty()
				|| selectedField.isEmpty() || newValue.isEmpty()) {
			alert("Error", "Please fill all edit fields correctly.");
			return;
		}

		boolean updated = false;

		for (Product product : productQueue) {
			if (product.getCode().equals(targetCode)) {
				switch (selectedField) {
				case "CODE":
					product.setCode(newValue);
					break;
				case "NAME":
					product.setName(newValue);
					break;
				case "QUANTITY":
					try {
						product.setQuantity(Integer.parseInt(newValue));
					} catch (NumberFormatException e) {
						alert("Invalid input", "Quantity must be a number!");
						return;
					}
					break;
				case "PRICE":
					try {
						product.setPrice(Double.parseDouble(newValue));
					} catch (NumberFormatException e) {
						alert("Invalid input", "Price must be a number!");
						return;
					}
					break;
				case "WAREHOUSE":
					product.setWarehouse(newValue);
					break;
				case "DESCRIPTION":
					product.setDescription(newValue);
					break;
				default:
					alert("Invalid field", "Invalid field selected!");
					return;
				}
				updated = true;
			}
		}

		if (updated) {
			Products_tbl.refresh();
			clearEditFields();
		} else {
			alert("Invalid code", "Product with code " + targetCode + " not found.");
		}
	}

	@FXML
	private void deleteProduct() {
		try {
			String delcode = PRcode_fld.getText();
			Iterator<Product> iterator = productQueue.iterator();

			while (iterator.hasNext()) {
				Product product = iterator.next();
				if (product.getCode().equals(delcode)) {
					iterator.remove();
				}
			}

			refreshTable();
			clearDeleteFields();
		} catch (Exception e) {
			alert("Error", "Invalid input!");
		}
	}

	@FXML
	private void FIFO() {
		if (!productQueue.isEmpty()) {
			productQueue.poll();
			refreshTable();
		}
	}

	protected void refreshTable() {
		ObservableList<Product> observableList = FXCollections.observableArrayList(productQueue);
		Products_tbl.setItems(observableList);
	}

	private void clearAddFields() {
		Pcode_fld.clear();
		Pname_fld.clear();
		Pqty_fld.clear();
		Pprice_fld.clear();
		Pwhouse_fld.clear();
		Pdscrp_fld.clear();
	}

	private void clearEditFields() {
		PEcode_fld.clear();
		PEselect.setValue(null);
		PEchange_fld.clear();
		newEdit_txt.setText("");
	}

	private void clearDeleteFields() {
		PRcode_fld.clear();
	}

	private void alert(String title, String text) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(text);
		alert.showAndWait();
	}
}
