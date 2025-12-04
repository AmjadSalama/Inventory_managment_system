package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.text.Text;

public class Dashboard extends SwitchScene {

	@FXML
	protected Text pcount_txt, icount_txt, wcount_txt, ecount_txt, lcount_txt, ocount_txt;

	@FXML
	public void initialize() {
		ProductCount();
		LowStockCount();
		OutOfStockCount();
		ItemsCount();
		countCSVfile("src\\employees.csv", ecount_txt);
		countCSVfile("src\\warehouses.csv", wcount_txt);
		user();
	}

	private void ProductCount() {
		int pcount = Product.getProductQueueSize();
		pcount_txt.setText(String.valueOf(pcount));
	}

	private void LowStockCount() {
		int lowStockCount = 0;

		for (Product product : Product.getProductQueue()) {
			if (product.getQuantity() < 10 && product.getQuantity() != 0) {
				lowStockCount++;
			}
		}

		lcount_txt.setText(String.valueOf(lowStockCount));
	}

	private void OutOfStockCount() {
		int OutOfStockCount = 0;

		for (Product product : Product.getProductQueue()) {
			if (product.getQuantity() == 0) {
				OutOfStockCount++;
			}
		}

		ocount_txt.setText(String.valueOf(OutOfStockCount));
	}

	private void ItemsCount() {
		int ItemsCount = 0;

		for (Product product : Product.getProductQueue()) {
			ItemsCount += product.getQuantity();
		}

		icount_txt.setText(String.valueOf(ItemsCount));
	}

	public void countCSVfile(String file, Text text) {
		int count = 0;
		try (BufferedReader read = new BufferedReader(new FileReader(file))) {
			String line;
			read.readLine();
			while ((line = read.readLine()) != null) {
				if (!line.trim().isEmpty()) {
					count++;
				}
			}
		} catch (IOException e) {
			System.out.println("Error reading file: " + e.getMessage());
		}
		text.setText(String.valueOf(count));
	}

}
