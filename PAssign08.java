/**
 * File: csci1302/keypad/KeyPadPane.java
 * Package: keypad
 * @author Andrew Lantz
 * Created on: Nov 10, 2025
 * Last Modified:  Nov 11, 2021
 * Description:  Extended GridPane that creates a KeyPad with either an ATM or phone-esque 
 * 			Button arrangement
 * Small change to trigger update
 */

package passign08;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;
import keypad.KeyPadPane;


public class PAssign08 extends Application {
	
	private static final String ACCESS_CODE = "1234";
	private static final int MAX_LEN = 8;
	
	private final StringBuilder buffer = new StringBuilder();
	private TextField display;
	
	@Override
	public void start(Stage stage) {
		
		Label title = new Label("Keypad");
		display = new TextField();
		display.setEditable(false);
		display.setAlignment(Pos.CENTER_RIGHT);
		display.setFont(Font.font("Monospaced", 16));
		
		VBox top = new VBox(6, title, display);
		top.setAlignment(Pos.CENTER);
		top.setPadding(new Insets(10));
		
		KeyPadCustomPane keypad = new KeyPadCustomPane();
		keypad.setHgap(5);
		keypad.setVgap(5);
		keypad.setPadding(new Insets(8));
		
		Button delete = new Button("DELETE");
		Button enter = new Button ("ENTER");
		HBox bottom = new HBox(10, delete, enter);
		bottom.setAlignment(Pos.CENTER);
		bottom.setPadding(new Insets(10));
		
		keypad.setKeyListener(key -> {
			if (key == null) return;
			String t = key.trim();
			if (t.length() == 1 && Character.isDigit(t.charAt(0))) {
				if (buffer.length() < MAX_LEN) {
					buffer.append(t);
					updateDisplay();
				}
			}
			
			if (t.equals("*") || t.equals("#")) {
				doEnter();
			}
		});
		
		delete.setOnAction(e -> {
			buffer.setLength(0);
			updateDisplay();
		});
		
		enter.setOnAction(e -> doEnter());
		
		BorderPane root = new BorderPane();
		root.setTop(top);
		root.setCenter(keypad);
		root.setBottom(bottom);
		root.setPadding(new Insets(8));
		
		stage.setScene(new Scene(root, 280, 360));
		stage.setTitle("PAssign08");
		stage.show();
		
	}
	
	private void doEnter() {
		String entered = buffer.toString();
		display.setText(entered.equals(ACCESS_CODE) ? "ACCESS GRANTED" : "ACCESS DENIED");
		buffer.setLength(0);
		
	}
	
	private void updateDisplay() {
		display.setText(buffer.toString());
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}


class KeyPadCustomPane extends KeyPadPane {
	public interface KeyListener { void onKeyPress(String keyText); }
	private KeyListener listener;
	
	public KeyPadCustomPane() {
		super();
	}
	
	public void setKeyListener(KeyListener listener) {
		this.listener = listener;
		
		for (javafx.scene.Node n : getChildren()) {
			if (n instanceof javafx.scene.control.Button) {
				javafx.scene.control.Button b = (javafx.scene.control.Button) n;
				b.setOnAction(e -> {
					if (this.listener != null) this.listener.onKeyPress(b.getText());
				});
			}
		}
	}
}
