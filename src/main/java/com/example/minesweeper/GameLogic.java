package com.example.minesweeper;
import java.util.Random;

public class GameLogic {
    private final int rows;
    private final int cols;
    private final Cell[][] grid;
    private int mines;
    private int safeCells;
    private int visibleCells;

    private boolean gameOver = false;

    public GameLogic(int rows, int cols, int mines) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new Cell[rows][cols];
        addMines(mines);
        createField();
        countMines();

    }

    private void addMines(int totalMines){
        Random r = new Random();

        while(mines < totalMines){

            Cell c = new Cell(true);

            int x = r.nextInt(rows);
            int y = r.nextInt(cols);

            if(grid[x][y] == null){
               grid[x][y] = c;
               mines++;
            }
        }

    }
    private void createField(){
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if(grid[i][j] == null){
                    grid[i][j] = new Cell(false);
                    safeCells++;
                }
            }
        }
    }
    private void countMines(){
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if(!grid[i][j].isMine()){
                    grid[i][j].setValue(countCell(i,j));
                }
            }
        }
    }

    private int countCell(int x, int y){
        int count = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {

                if((x+i != -1 && y+j != -1) && (x+i < rows && y+j < cols)){
                    if(!(x+i == x && y+j == y)){
                        if(grid[x+i][y+j].isMine()){
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }
    public void revealCell(int x, int y){
        grid[x][y].setVisible(true);
        Cell c = grid[x][y];
        if(c.isMine()){
            gameOver = true;
        }else{
            visibleCells++;
        }
    }
    public Cell getCell(int x, int y){
        return grid[x][y];
    }

    public boolean isGameOver(){
        return gameOver;
    }
    public boolean isGameWon(){
        return visibleCells == safeCells;
    }
    public void toggleFlag(int x, int y) {
        if (!grid[x][y].isVisible()) {
            boolean current = grid[x][y].isFlagged();
            grid[x][y].setFlagged(!current);
        }
    }
}
