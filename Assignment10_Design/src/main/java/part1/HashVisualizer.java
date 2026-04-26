package part1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HashVisualizer extends Application {

    private static final int M = 5;

    private SeparateChainingHashST<String, String> table;

    private HBox[] bucketRows;
    private TextArea logArea;

    @Override
    public void start(Stage stage) {
        table = new SeparateChainingHashST<>(M);
        bucketRows = new HBox[M];

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(15));

        TextField keyInput = new TextField();
        keyInput.setPromptText("Enter Key (ex: Apple)");

        TextField valInput = new TextField();
        valInput.setPromptText("Enter Value (ex: 100)");

        Button btnInsert = new Button("Insert");

        HBox topBox = new HBox(10, new Label("Key:"), keyInput, new Label("Value:"), valInput, btnInsert);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(0, 0, 20, 0));
        root.setTop(topBox);

        VBox centerBox = new VBox(15);
        for (int i = 0; i < M; i++) {
            HBox row = new HBox(10);
            row.setAlignment(Pos.CENTER_LEFT);

            Label bucketLabel = new Label("Bucket " + i + ": ");
            bucketLabel.setStyle("-fx-font-weight: bold; -fx-min-width: 70px;");

            bucketRows[i] = new HBox(5);

            row.getChildren().addAll(bucketLabel, bucketRows[i]);
            centerBox.getChildren().add(row);
        }
        root.setCenter(centerBox);

        logArea = new TextArea();
        logArea.setEditable(false);
        logArea.setPrefRowCount(6);
        root.setBottom(logArea);

        btnInsert.setOnAction(e -> {
            String key = keyInput.getText();
            String val = valInput.getText();

            if (key.isEmpty() || val.isEmpty()) {
                logArea.appendText("Please enter both a key and a value!\n");
                return;
            }

            int hashIndex = (key.hashCode() & 0x7fffffff) % M;

            table.put(key, val);

            Label nodeBox = new Label("[" + key + ", " + val + "] -> ");
            nodeBox.setStyle("-fx-background-color: lightblue; -fx-border-color: gray; -fx-padding: 5px;");
            bucketRows[hashIndex].getChildren().add(nodeBox);

            logArea.appendText("--- Inserting [" + key + ", " + val + "] ---\n");
            logArea.appendText("Step 1: Calculating Hash. (hashCode & 0x7fffffff) % " + M + "\n");
            logArea.appendText("Step 2: The hash index is " + hashIndex + "\n");
            logArea.appendText("Step 3: Going to Bucket " + hashIndex + " and adding node to the chain.\n\n");

            keyInput.clear();
            valInput.clear();
        });

        Scene scene = new Scene(root, 650, 450);
        stage.setTitle("Separate Chaining Hash Table Visualizer");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}