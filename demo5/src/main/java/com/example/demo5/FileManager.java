package com.example.demo5;

import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.Optional;

public class FileManager {
    private final Pane parent;
    private double nextY = 20;
    private final double spacing = 20;

    public FileManager(Pane parent) {
        this.parent = parent;
    }

    public void addImage(Stage stage) {
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg", "*.gif"));
        File file = chooser.showOpenDialog(stage);
        if (file == null) return;

        Image img = new Image(file.toURI().toString());
        ImageView iv = new ImageView(img);
        iv.setFitWidth(160);
        iv.setPreserveRatio(true);

        // Stack vertically with spacing
        iv.setX(20);
        iv.setY(nextY);
        nextY += iv.getFitHeight() + spacing;
        if (nextY > parent.getHeight() - 100) nextY = 20;

        makeDraggable(iv);
        addRightClickMenu(iv);

        parent.getChildren().add(iv);
    }

    private void makeDraggable(ImageView iv) {
        final double[] dragDelta = new double[2];
        iv.setOnMousePressed(e -> {
            if (e.getButton() != MouseButton.PRIMARY) return;
            dragDelta[0] = e.getSceneX() - iv.getX();
            dragDelta[1] = e.getSceneY() - iv.getY();
        });

        iv.setOnMouseDragged(e -> {
            if (e.getButton() != MouseButton.PRIMARY) return;
            iv.setX(e.getSceneX() - dragDelta[0]);
            iv.setY(e.getSceneY() - dragDelta[1]);
        });
    }

    private void addRightClickMenu(ImageView iv) {
        ContextMenu menu = new ContextMenu();

        MenuItem delete = new MenuItem("Delete");
        MenuItem resize = new MenuItem("Resize");
        MenuItem rotate = new MenuItem("Rotate");

        delete.setOnAction(e -> parent.getChildren().remove(iv));

        resize.setOnAction(e -> {
            TextInputDialog dlg = new TextInputDialog(String.valueOf(iv.getFitWidth()));
            dlg.setTitle("Resize Image");
            dlg.setHeaderText(null);
            dlg.setContentText("New width:");
            Optional<String> result = dlg.showAndWait();
            result.ifPresent(s -> {
                try {
                    double w = Double.parseDouble(s);
                    iv.setFitWidth(w);
                    iv.setPreserveRatio(true);
                } catch (NumberFormatException ignored) {}
            });
        });

        rotate.setOnAction(e -> {
            TextInputDialog dlg = new TextInputDialog(String.valueOf(iv.getRotate()));
            dlg.setTitle("Rotate Image");
            dlg.setHeaderText(null);
            dlg.setContentText("Degrees:");
            Optional<String> result = dlg.showAndWait();
            result.ifPresent(s -> {
                try {
                    double deg = Double.parseDouble(s);
                    iv.setRotate(deg);
                } catch (NumberFormatException ignored) {}
            });
        });

        menu.getItems().addAll(resize, rotate, delete);

        iv.setOnContextMenuRequested((ContextMenuEvent e) -> menu.show(iv, e.getScreenX(), e.getScreenY()));
    }
}
