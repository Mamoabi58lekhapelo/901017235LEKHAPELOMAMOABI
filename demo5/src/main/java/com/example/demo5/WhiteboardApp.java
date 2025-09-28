package com.example.demo5;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class WhiteboardApp extends Application {

    private CanvasManager canvasManager;
    private TextManager textManager;
    private FileManager fileManager;

    @Override
    public void start(Stage stage) {

        // --- Drawing Board ---
        Canvas drawingCanvas = new Canvas(560, 520);
        Pane drawingPane = new Pane(drawingCanvas);
        drawingPane.setStyle(
                "-fx-background-radius: 15; " +
                        "-fx-background-color: linear-gradient(to bottom, #ffe6f0, #ffd1e8); " +
                        "-fx-border-color: #f48fb1; -fx-border-width: 4; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10,0.5,0,2);"
        );

        // --- Text Board ---
        Pane textPane = new Pane();
        textPane.setPrefSize(300, 520);
        textPane.setStyle(
                "-fx-background-radius: 15; " +
                        "-fx-background-color: linear-gradient(to bottom, #f3e5f5, #e1bee7); " +
                        "-fx-border-color: #ba68c8; -fx-border-width: 3; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10,0.5,0,2);"
        );

        // --- Image/Sticker Board ---
        Pane imagePane = new Pane();
        imagePane.setPrefSize(300, 520);
        imagePane.setStyle(
                "-fx-background-radius: 15; " +
                        "-fx-background-color: linear-gradient(to bottom, #ffe0b2, #ffcc80); " +
                        "-fx-border-color: #ff9800; -fx-border-width: 3; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10,0.5,0,2);"
        );

        // --- Managers ---
        canvasManager = new CanvasManager(drawingCanvas);
        textManager = new TextManager(textPane);
        fileManager = new FileManager(imagePane);

        // --- Controls ---
        ColorPicker drawColorPicker = new ColorPicker(Color.HOTPINK);
        drawColorPicker.setOnAction(e -> canvasManager.setColor(drawColorPicker.getValue()));

        ComboBox<String> brushCombo = new ComboBox<>();
        brushCombo.getItems().addAll("Normal", "Highlighter", "Neon");
        brushCombo.setValue("Normal");
        brushCombo.setOnAction(e -> canvasManager.setBrushStyle(brushCombo.getValue()));

        ComboBox<String> fontCombo = new ComboBox<>();
        fontCombo.getItems().addAll("Arial", "Verdana", "Comic Sans MS", "Pacifico", "Dancing Script");
        fontCombo.setValue("Pacifico");
        fontCombo.setOnAction(e -> textManager.setFontFamily(fontCombo.getValue()));

        ColorPicker textColorPicker = new ColorPicker(Color.DARKVIOLET);
        textColorPicker.setOnAction(e -> textManager.setTextColor(textColorPicker.getValue()));

        Button drawBtn = new Button("✏️ Draw");
        drawBtn.setOnAction(e -> canvasManager.enableDrawing());

        Button eraserBtn = new Button("🧹 Eraser");
        eraserBtn.setOnAction(e -> canvasManager.enableEraser());

        Button addTextBtn = new Button("📝 Add Text");
        addTextBtn.setOnAction(e -> textManager.addText());

        Button addImgBtn = new Button("🖼️ Add Image");
        addImgBtn.setOnAction(e -> fileManager.addImage(stage));

        Button clearDrawBtn = new Button("🗑️ Clear Drawing");
        clearDrawBtn.setOnAction(e -> canvasManager.clear());

        ToolBar toolBar = new ToolBar(
                new Label("Brush:"), brushCombo,
                new Label(" Color:"), drawColorPicker,
                new Separator(),
                drawBtn, eraserBtn,
                new Separator(),
                new Label("Text Font:"), fontCombo,
                new Label("Text Color:"), textColorPicker,
                addTextBtn, addImgBtn, clearDrawBtn
        );

        // --- Labeled Boards ---
        Label drawingLabel = new Label("🎨 Drawing Board");
        drawingLabel.setFont(Font.font("Pacifico", FontWeight.BOLD, 18));
        drawingLabel.setTextFill(Color.HOTPINK);

        Label textLabel = new Label("📝 Text Board");
        textLabel.setFont(Font.font("Pacifico", FontWeight.BOLD, 18));
        textLabel.setTextFill(Color.MEDIUMPURPLE);

        Label imageLabel = new Label("🖼️ Image Board");
        imageLabel.setFont(Font.font("Pacifico", FontWeight.BOLD, 18));
        imageLabel.setTextFill(Color.ORANGE);

        VBox drawingBox = new VBox(drawingLabel, drawingPane);
        drawingBox.setSpacing(6);

        VBox textBox = new VBox(textLabel, textPane);
        textBox.setSpacing(6);

        VBox imageBox = new VBox(imageLabel, imagePane);
        imageBox.setSpacing(6);

        HBox boards = new HBox(drawingBox, textBox, imageBox);
        boards.setSpacing(12);
        boards.setStyle("-fx-padding: 12; -fx-alignment: top-center;");

        // --- Root Layout ---
        BorderPane root = new BorderPane();
        root.setTop(toolBar);
        root.setCenter(boards);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #ffe6f0, #ffd1e8);");

        Scene scene = new Scene(root, 1200, 640);

        // --- Internal CSS for buttons ---
        String css = """
            .button {
                -fx-background-radius: 12;
                -fx-font-weight: bold;
                -fx-text-fill: white;
                -fx-background-color: #f48fb1;
                -fx-cursor: hand;
                -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 4,0.5,0,1);
            }
            .button:hover { -fx-background-color: #ec407a; -fx-scale-x:1.05; -fx-scale-y:1.05; }
        """;
        scene.getStylesheets().add("data:text/css," + css.replace("\n", ""));

        stage.setTitle("✨ Lilly WhiteBoard — Cute Edition ✨");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
