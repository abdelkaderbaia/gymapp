package com.gym.controller;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import com.gym.service.AccessService;
import com.gym.util.RfidSimulator;


public class MainController {
@FXML private TextArea txtLog;
@FXML private TextField rfidField;
@FXML private Label lblStatus;


private final AccessService accessService = new AccessService();


@FXML
public void initialize() {
txtLog.setText("تطبيق إدارة الصالة - جاهز\n");
}


@FXML
private void onSimulateRfid() {
try {
String code = rfidField.getText().trim();
if (code.isEmpty()) {
code = RfidSimulator.generateSample();
rfidField.setText(code);
}
String res = accessService.handleRfidScan(code);
txtLog.appendText("RFID: " + code + " -> " + res + "\n");
lblStatus.setText("Last scan: " + code);
} catch (Exception e) {
txtLog.appendText("خطأ: " + e.getMessage() + "\n");
}
}
}