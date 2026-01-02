import com.example.minesweeper.GameLogic;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Minesweeper extends Application {

    // Nastavení velikosti
    private static final int ROWS = 10;
    private static final int COLS = 10;
    private static final int TILE_SIZE = 40;

    // Propojení s Process (Logikou)
    private GameLogic gameLogic;

    // Pole tlačítek - držíme si je, abychom mohli měnit jejich text/barvu
    private Button[][] buttons = new Button[ROWS][COLS];

    @Override
    public void start(Stage stage) {
        // Inicializace logiky (15 min)
        gameLogic = new GameLogic(ROWS, COLS, 15);

        GridPane grid = new GridPane();

        // 1. Vytvoření mřížky tlačítek
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                Button btn = new Button();
                btn.setPrefSize(TILE_SIZE, TILE_SIZE);
                // Nastavíme trochu hezčí font
                btn.setFont(Font.font("Verdana", FontWeight.BOLD, 14));

                // Uložíme souřadnice pro použití v lambdě
                int finalR = r;
                int finalC = c;

                // 2. Obsluha kliknutí myší
                btn.setOnMouseClicked(e -> {
                    // Pokud už je konec hry, nereaguj
                    if (gameLogic.isGameOver()) return;

                    if (e.getButton() == MouseButton.PRIMARY) {
                        // Levé tlačítko -> Odhalit
                        gameLogic.reveal(finalR, finalC);
                    } else if (e.getButton() == MouseButton.SECONDARY) {
                        // Pravé tlačítko -> Vlaječka
                        gameLogic.toggleFlag(finalR, finalC);
                    }

                    // 3. KLÍČOVÝ KROK: Po akci aktualizuj vzhled
                    updateView();

                    // Kontrola konce hry (volitelné zobrazení dialogu)
                    checkGameState();
                });

                // Uložíme tlačítko do pole a přidáme do grafiky
                buttons[r][c] = btn;
                grid.add(btn, c, r);
            }
        }

        Scene scene = new Scene(grid, COLS * TILE_SIZE, ROWS * TILE_SIZE);
        stage.setTitle("JavaFX Minesweeper");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Tato metoda projde celou herní plochu a nastaví tlačítkům
     * text a barvu podle toho, co je aktuálně v datech (GameLogic).
     */
    private void updateView() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                Cell cell = gameLogic.getCell(r, c); // Získání dat z modelu
                Button btn = buttons[r][c];          // Získání tlačítka z UI

                if (cell.isRevealed()) {
                    // ODHALENÉ POLÍČKO
                    btn.setDisable(true); // Nejde znovu kliknout

                    if (cell.isMine()) {
                        btn.setText("💣");
                        btn.setStyle("-fx-background-color: #ff4444; -fx-text-fill: black;"); // Červená
                    } else {
                        int neighbors = cell.getNeighborMines();
                        if (neighbors > 0) {
                            btn.setText(String.valueOf(neighbors));
                            btn.setStyle(getColorForNumber(neighbors)); // Obarvení čísla
                        } else {
                            btn.setText(""); // Prázdné políčko
                            btn.setStyle("-fx-background-color: #cccccc;"); // Šedá
                        }
                    }
                } else if (cell.isFlagged()) {
                    // VLAJEČKA
                    btn.setText("🚩");
                    btn.setStyle("-fx-text-fill: red;");
                } else {
                    // SKRYTÉ POLÍČKO (Reset do původního stavu)
                    btn.setText("");
                    btn.setStyle(null);
                    btn.setDisable(false);
                }
            }
        }
    }

    // Pomocná metoda pro barvičky čísel (jako v originále)
    private String getColorForNumber(int number) {
        switch (number) {
            case 1: return "-fx-text-fill: blue;";
            case 2: return "-fx-text-fill: green;";
            case 3: return "-fx-text-fill: red;";
            case 4: return "-fx-text-fill: darkblue;";
            default: return "-fx-text-fill: black;";
        }
    }

    private void checkGameState() {
        if (gameLogic.isGameWon()) {
            new Alert(Alert.AlertType.INFORMATION, "Vyhrál jsi!").showAndWait();
        } else if (gameLogic.isGameLost()) {
            new Alert(Alert.AlertType.ERROR, "Bouchlo to! Prohra.").showAndWait();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}