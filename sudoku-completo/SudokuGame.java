import java.util.Scanner;

public class SudokuGame {
    private Cell[][] board = new Cell[9][9];

    public void initializeFromArgs(String[] args) {
        for (String arg : args) {
            String[] parts = arg.split(";");
            String[] coords = parts[0].split(",");
            int x = Integer.parseInt(coords[0]);
            int y = Integer.parseInt(coords[1]);
            int value = Integer.parseInt(parts[1]);
            boolean isFixed = Boolean.parseBoolean(parts[2]);
            board[y][x] = new Cell(value, isFixed);
        }
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 9; j++)
                if (board[i][j] == null) board[i][j] = new Cell(0, false);
    }

    public void play() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            display();
            System.out.print("Digite linha (0-8), coluna (0-8) e valor (1-9), ou -1 para sair: ");
            int row = scanner.nextInt();
            if (row == -1) break;
            int col = scanner.nextInt();
            int val = scanner.nextInt();
            if (!board[row][col].isFixed()) {
                board[row][col].setValue(val);
            } else {
                System.out.println("Célula fixa! Não pode ser alterada.");
            }
        }
    }

    private void display() {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) System.out.println("+-------+-------+-------+");
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0) System.out.print("| ");
                int val = board[i][j].getValue();
                System.out.print(val == 0 ? ". " : val + " ");
            }
            System.out.println("|");
        }
        System.out.println("+-------+-------+-------+");
    }
}
