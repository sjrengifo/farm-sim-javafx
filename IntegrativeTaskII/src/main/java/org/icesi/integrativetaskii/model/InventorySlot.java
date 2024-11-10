package org.icesi.integrativetaskii.model;

import javafx.scene.image.Image;

public class InventorySlot {
    private Image itemImage;
    private int itemCount;
    private boolean isSelected;

    public InventorySlot(Image itemImage, int itemCount, boolean isSelected) {
        this.itemImage = itemImage;
        this.itemCount = itemCount;
        this.isSelected = isSelected;
    }

    // Métodos getter y setter
    public Image getItemImage() {
        return itemImage;
    }

    public void setItemImage(Image itemImage) {
        this.itemImage = itemImage;
    }

    public int getItemCount() {
        return itemCount;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}
