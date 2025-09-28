package com.example.demo5;

import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextInputDialog;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.util.Optional;

public class TextManager {
    private final Pane parent;
    private String fontFamily = "Arial";
    private Color textColor = Color.DARKVIOLET;
    private double nextY = 30;

    public TextManager(Pane parent) {
        this.parent = parent;
    }

    public void setFontFamily(String family) {
        if (family != null) this.fontFamily = family;
    }

    public void setTextColor(Color color) {
        if (color != null) this.textColor = color;
    }

    public void addText() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Add Text");
        dialog.setHeaderText(null);
        dialog.setContentText("Enter text:");
        Optional<String> result = dialog.showAndWait();

        result.ifPresent(input -> {
            Text t = new Text(12, nextY, input);
            t.setFont(new Font(fontFamily, 20));
            t.setFill(textColor);
            makeDraggable(t);
            addRightClickMenu(t);
            parent.getChildren().add(t);
            nextY += 28;
        });
    }

    private void makeDraggable(Text t) {
        final double[] dragDelta = new double[2];
        t.setOnMousePressed((MouseEvent e) -> {
            dragDelta[0] = e.getSceneX() - t.getX();
            dragDelta[1] = e.getSceneY() - t.getY();
        });
        t.setOnMouseDragged((MouseEvent e) -> {
            double newX = e.getSceneX() - dragDelta[0];
            double newY = e.getSceneY() - dragDelta[1];
            if (newX >= 0 && newX <= parent.getWidth() - 50 &&
                    newY >= 0 && newY <= parent.getHeight() - 20) {
                t.setX(newX);
                t.setY(newY);
            }
        });
    }

    private void addRightClickMenu(Text t) {
        ContextMenu menu = new ContextMenu();
        MenuItem edit = new MenuItem("Edit");
        MenuItem delete = new MenuItem("Delete");
        MenuItem bringFront = new MenuItem("Bring To Front");
        MenuItem sendBack = new MenuItem("Send To Back");

        edit.setOnAction(e -> {
            TextInputDialog dlg = new TextInputDialog(t.getText());
            dlg.setTitle("Edit Text");
            dlg.setHeaderText(null);
            dlg.setContentText("Update text:");
            dlg.showAndWait().ifPresent(t::setText);
        });

        delete.setOnAction(e -> parent.getChildren().remove(t));
        bringFront.setOnAction(e -> t.toFront());
        sendBack.setOnAction(e -> t.toBack());

        menu.getItems().addAll(edit, delete, bringFront, sendBack);

        t.setOnContextMenuRequested((ContextMenuEvent e) -> menu.show(t, e.getScreenX(), e.getScreenY()));
    }
}
