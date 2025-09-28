package com.example.demo5;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class CanvasManager {
    private final Canvas canvas;
    private final GraphicsContext gc;
    private Color currentColor = Color.HOTPINK;
    private String brushStyle = "Normal"; // Normal, Highlighter, Neon
    private boolean drawingEnabled = true;
    private boolean eraserEnabled = false;

    public CanvasManager(Canvas canvas) {
        this.canvas = canvas;
        this.gc = canvas.getGraphicsContext2D();
        clear();
        setupDrawing();
    }

    public void setColor(Color color) {
        this.currentColor = color;
        this.eraserEnabled = false;
    }

    public void setBrushStyle(String style) {
        this.brushStyle = style != null ? style : "Normal";
    }

    public void enableDrawing() {
        this.drawingEnabled = true;
        this.eraserEnabled = false;
    }

    public void enableEraser() {
        this.drawingEnabled = true;
        this.eraserEnabled = true;
    }

    private void setupDrawing() {
        canvas.addEventHandler(MouseEvent.MOUSE_PRESSED, (MouseEvent e) -> {
            if (!drawingEnabled) return;
            drawStart(e.getX(), e.getY());
        });

        canvas.addEventHandler(MouseEvent.MOUSE_DRAGGED, (MouseEvent e) -> {
            if (!drawingEnabled) return;
            drawTo(e.getX(), e.getY());
        });

        canvas.addEventHandler(MouseEvent.MOUSE_RELEASED, (MouseEvent e) -> {
            if (!drawingEnabled) return;
            gc.closePath();
            gc.setGlobalAlpha(1.0);
        });
    }

    private void drawStart(double x, double y) {
        if (eraserEnabled) {
            gc.setStroke(Color.WHITE);
            gc.setLineWidth(20);
            gc.beginPath();
            gc.moveTo(x, y);
            gc.stroke();
            return;
        }

        switch (brushStyle) {
            case "Highlighter" -> {
                gc.setGlobalAlpha(0.25);
                gc.setStroke(currentColor);
                gc.setLineWidth(30);
            }
            case "Neon" -> {
                gc.setGlobalAlpha(0.25);
                gc.setStroke(currentColor.brighter());
                gc.setLineWidth(18);
                gc.beginPath();
                gc.moveTo(x, y);
                gc.stroke();

                gc.setGlobalAlpha(1.0);
                gc.setStroke(currentColor);
                gc.setLineWidth(6);
            }
            default -> {
                gc.setGlobalAlpha(1.0);
                gc.setStroke(currentColor);
                gc.setLineWidth(2);
            }
        }
        gc.beginPath();
        gc.moveTo(x, y);
        gc.stroke();
    }

    private void drawTo(double x, double y) {
        if (eraserEnabled) {
            gc.setStroke(Color.WHITE);
            gc.setLineWidth(20);
            gc.lineTo(x, y);
            gc.stroke();
            return;
        }

        switch (brushStyle) {
            case "Highlighter" -> {
                gc.setGlobalAlpha(0.25);
                gc.setStroke(currentColor);
                gc.setLineWidth(30);
                gc.lineTo(x, y);
                gc.stroke();
            }
            case "Neon" -> {
                gc.setGlobalAlpha(0.25);
                gc.setStroke(currentColor.brighter());
                gc.setLineWidth(18);
                gc.lineTo(x, y);
                gc.stroke();

                gc.setGlobalAlpha(1.0);
                gc.setStroke(currentColor);
                gc.setLineWidth(6);
                gc.beginPath();
                gc.moveTo(x, y);
                gc.lineTo(x, y);
                gc.stroke();
            }
            default -> {
                gc.setGlobalAlpha(1.0);
                gc.setStroke(currentColor);
                gc.setLineWidth(2);
                gc.lineTo(x, y);
                gc.stroke();
            }
        }
    }

    public void clear() {
        gc.setGlobalAlpha(1.0);
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }
}
