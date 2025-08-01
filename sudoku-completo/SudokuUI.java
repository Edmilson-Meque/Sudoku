import javax.swing.*;
import java.awt.*;

public class SudokuUI extends JFrame {
    private CellUI[][] cells = new CellUI[9][9];

    public SudokuUI(String[] args) {
        super("Sudoku - Interface Gráfica");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(9, 9));

        CellData[][] board = SudokuUtils.parseArgs(args);

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                cells[i][j] = new CellUI(board[i][j]);
                add(cells[i][j]);
            }
        }

        setSize(500, 500);
        setVisible(true);
    }
}
