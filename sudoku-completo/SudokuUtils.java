public class SudokuUtils {
    public static CellData[][] parseArgs(String[] args) {
        CellData[][] board = new CellData[9][9];
        for (String arg : args) {
            String[] parts = arg.split(";");
            String[] coords = parts[0].split(",");
            int x = Integer.parseInt(coords[0]);
            int y = Integer.parseInt(coords[1]);
            int value = Integer.parseInt(parts[1]);
            boolean isFixed = Boolean.parseBoolean(parts[2]);
            board[y][x] = new CellData(value, isFixed);
        }
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 9; j++)
                if (board[i][j] == null)
                    board[i][j] = new CellData(0, false);
        return board;
    }
}
