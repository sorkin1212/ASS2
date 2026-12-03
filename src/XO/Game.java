// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package XO;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public abstract class Game {

    private final PlayerType[][] gameBoard =
            new PlayerType[5][5];

    private PlayerType turn = PlayerType.X;
    private PlayerType winner;
    private boolean finished;

    public synchronized PlayerType getTurn() {
        return turn;
    }

    public synchronized PlayerType getWinner() {
        return winner;
    }

    public synchronized boolean isFinished() {
        return finished;
    }

    // Set the current player's turn.
    private synchronized void setTurn(PlayerType turn) {
        this.turn = turn;
    }

    // Set the winner of the game.
    private synchronized void setWinner(PlayerType winner) {
        this.winner = winner;
    }

    // Set the game status.
    private synchronized void setFinished(boolean finished) {
        this.finished = finished;
    }

    // Return all available cells.
    public synchronized List<Cell> getFreeCells() {

        List<Cell> cells = new ArrayList<>();

        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {

                if (gameBoard[r][c] == null) {
                    cells.add(new Cell(r, c));
                }
            }
        }

        return cells;
    }

    // Print the current game board.
    public synchronized void printBoard() {

        for (PlayerType[] row : gameBoard) {
            for (PlayerType cell : row) {

                System.out.print(
                    (cell == null ? "." : cell) + " "
                );
            }

            System.out.println();
        }

        System.out.println();
    }

    // Validate and perform a move safely.
    public synchronized boolean play(
            PlayerType type, int r, int c) {

        if (finished || turn != type ||
            r < 0 || r >= 5 ||
            c < 0 || c >= 5 ||
            gameBoard[r][c] != null) {

            return false;
        }

        gameBoard[r][c] = type;

        printBoard();

        if (hasWon(type)) {

            setWinner(type);
            setFinished(true);

        } else if (getFreeCells().isEmpty()) {

            setFinished(true);
            System.out.println("Board is full");

        } else {

            setTurn(type == PlayerType.X
                    ? PlayerType.O : PlayerType.X);
        }

        notifyAll();

        return true;
    }

    // Select a random available cell.
    public synchronized void randomMove(PlayerType type) {

        if (finished || turn != type) {
            return;
        }

        List<Cell> free = getFreeCells();

        if (free.isEmpty()) {

            setFinished(true);
            System.out.println("Board is full");
            notifyAll();

            return;
        }

        Cell cell = free.get(
            ThreadLocalRandom.current().nextInt(free.size())
        );

        play(type, cell.getRow(), cell.getCol());
    }

    // Wait until the player's turn.
    public synchronized boolean awaitTurn(PlayerType type)
            throws InterruptedException {

        while (!finished && turn != type) {
            wait();
        }

        return !finished;
    }

    // Stop the game and release waiting threads.
    public synchronized void stopGame() {

        setFinished(true);
        notifyAll();
    }

    // Check for four consecutive identical symbols.
    private boolean hasWon(PlayerType type) {

        int[][] directions = {
            {0, 1},
            {1, 0},
            {1, 1},
            {1, -1}
        };

        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                for (int[] d : directions) {

                    int endR = r + 3 * d[0];
                    int endC = c + 3 * d[1];

                    if (endR < 0 || endR >= 5 ||
                        endC < 0 || endC >= 5) {

                        continue;
                    }

                    boolean match = true;

                    for (int k = 0; k < 4; k++) {

                        if (gameBoard[r + k * d[0]]
                                     [c + k * d[1]] != type) {

                            match = false;
                        }
                    }

                    if (match) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public abstract Player[] createPlayers();
}