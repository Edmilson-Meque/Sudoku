public class MainTerminal {
    public static void main(String[] args) {
        SudokuGame game = new SudokuGame();
        game.initializeFromArgs(args);
        game.play();
    }
}
