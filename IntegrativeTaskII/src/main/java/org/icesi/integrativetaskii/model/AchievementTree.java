package org.icesi.integrativetaskii.model;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class AchievementTree {
    private AchievementNode root;

    public AchievementTree() {
        this.root = null;
    }

    public void addAchievement(Achievement achievement) {
        root = addAchievementRec(root, achievement);
    }

    private AchievementNode addAchievementRec(AchievementNode node, Achievement achievement) {
        if (node == null) {
            return new AchievementNode(achievement);
        }

        int comparison = achievement.getName().compareTo(node.getAchievement().getName());
        if (comparison < 0) {
            node.setLeft(addAchievementRec(node.getLeft(), achievement));
        } else if (comparison > 0) {
            node.setRight(addAchievementRec(node.getRight(), achievement));
        }
        return node;
    }

    public void paint(GraphicsContext gc, double x, double y) {
        // Dibujar fondo del menú con un rectángulo negro semi-transparente
        gc.setFill(Color.BLACK);
        gc.setGlobalAlpha(0.7);  // Establecer transparencia
        gc.fillRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
        gc.setGlobalAlpha(1);  // Resetear la transparencia para otros dibujos

        // Pintar el árbol de logros en el centro de la pantalla, un poco más abajo
        double centerX = gc.getCanvas().getWidth() / 2; // Centro de la pantalla (horizontal)
        double centerY = gc.getCanvas().getHeight() / 2 - 50; // Ajuste para centrar los nodos
        paintNode(gc, root, centerX, centerY, 150);  // Llamada para pintar los nodos más grandes
    }

    private void paintNode(GraphicsContext gc, AchievementNode node, double x, double y, double offset) {
        if (node != null) {
            // Definir el tamaño de los nodos
            double nodeSize = 80;  // Tamaño adecuado para los nodos
            if (node.getAchievement().isCompleted()) {
                gc.setFill(Color.GREENYELLOW);  // Nodos de logros completados en blanco
            } else {
                gc.setFill(Color.GRAY);  // Nodos de logros no completados en gris
            }

            // Dibujar el nodo (logro)
            gc.fillOval(x - nodeSize / 2, y - nodeSize / 2, nodeSize, nodeSize);  // Nodo más grande

            // Configurar el texto: cambiar color a blanco con borde negro y fuente gruesa
            gc.setFont(Font.font("Arial", FontWeight.BOLD, 16));  // Fuente con grosor
            gc.setFill(Color.WHITE);  // Color de texto
            gc.setLineWidth(4);  // Aumentar el grosor de la línea para el borde del texto
            // Ahora obtener el ancho del texto de manera precisa usando Text
            Text text = new Text(node.getAchievement().getName());
            text.setFont(Font.font("Arial", FontWeight.BOLD, 16));  // Establecer la misma fuente que usamos
            double textWidth = text.getLayoutBounds().getWidth();  // Obtener el ancho real del texto

            // Ajustar para centrar el texto debajo del nodo
            double centeredTextX = x - textWidth / 2; // Ajustar para centrar el texto
            // Modificar la posición Y para acercar el texto más cerca del nodo
            double textPositionY = y + nodeSize / 2 + 30;  // Acomoda el texto más cerca del nodo

            // Pintar el texto debajo del nodo, centrado
            gc.strokeText(node.getAchievement().getName(), centeredTextX, textPositionY);  // Borde negro
            gc.setFill(Color.WHITE);  // Color negro para el texto dentro del nodo
            gc.fillText(node.getAchievement().getName(), centeredTextX, textPositionY);  // Texto dentro del nodo

            // Pintar los hijos (izquierda y derecha) con mayor distancia entre nodos
            double newOffset = offset / 1.4;  // Ajustar la distancia entre los nodos
            paintNode(gc, node.getLeft(), x - newOffset, y + 120, newOffset);  // Hijo izquierdo
            paintNode(gc, node.getRight(), x + newOffset, y + 120, newOffset);  // Hijo derecho
        }
    }

    public AchievementNode getRoot() {
        return root;
    }
}
