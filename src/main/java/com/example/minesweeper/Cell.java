package com.example.minesweeper;

public class Cell {

    private int value; // -1 = mine, 0-8 normal cell
    private final boolean isMine;
    private boolean visible = false;
    private boolean flagged = false;

    public Cell(boolean isMine) {
        this.isMine = isMine;
        this.value = isMine ? -1 : 0;
    }

    public int getValue() {
        return value;
    }

    public boolean isMine() {
        return isMine;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isFlagged() {
        return flagged;
    }

    public void setFlagged(boolean flagged) {
        this.flagged = flagged;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
