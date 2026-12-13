package com.enterprise.erp.desktop;

import com.enterprise.erp.desktop.api.BackendHealthClient;
import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ErpDesktopApplication extends Application {
    private final BackendHealthClient healthClient = new BackendHealthClient();

    @Override
    public void start(Stage stage) {
        Label title = new Label("Enterprise ERP");
        title.getStyleClass().add("page-title");
        Label subtitle = new Label("Desktop foundation · Centralized enterprise workspace");
        subtitle.getStyleClass().add("muted");
        Label status = new Label("Backend status: not checked");
        Button check = new Button("Check backend connection");
        check.setOnAction(event -> checkBackend(status, check));

        VBox content = new VBox(16, title, subtitle, status, check);
        content.setPadding(new Insets(32));
        Label footer = new Label("Phase 1 foundation · Not for production data");
        footer.getStyleClass().add("muted");

        BorderPane root = new BorderPane(content);
        root.setBottom(footer);
        BorderPane.setMargin(footer, new Insets(12, 32, 18, 32));
        Scene scene = new Scene(root, 1000, 680);
        scene.getStylesheets().add(getClass().getResource("/css/app.css").toExternalForm());

        stage.setTitle("Enterprise ERP");
        stage.setMinWidth(820);
        stage.setMinHeight(560);
        stage.setScene(scene);
        stage.show();
    }

    private void checkBackend(Label status, Button button) {
        button.setDisable(true);
        status.setText("Backend status: checking...");
        Task<String> task = new Task<>() {
            @Override
            protected String call() throws Exception {
                return healthClient.check();
            }
        };
        task.setOnSucceeded(event -> {
            status.setText("Backend status: " + task.getValue());
            button.setDisable(false);
        });
        task.setOnFailed(event -> {
            status.setText("Backend status: unavailable - " + task.getException().getMessage());
            button.setDisable(false);
        });
        Thread worker = new Thread(task, "erp-health-check");
        worker.setDaemon(true);
        worker.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
