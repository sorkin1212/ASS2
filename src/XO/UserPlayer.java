// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package XO;

import java.util.Scanner;

public class UserPlayer extends Player {

    private final Scanner input;

    public UserPlayer(PlayerType type, Game game,
                      Scanner input) {

        super(type, game);
        this.input = input;
    }

    @Override
    public void run() {

        try {

            while (game.awaitTurn(type)) {

                // Read input without locking the game board.
                System.out.println(
                    "Enter row and column (1-5) for "
                    + type + ":"
                );

                if (!input.hasNextLine()) {

                    game.stopGame();
                    return;
                }

                String[] parts =
                        input.nextLine().trim().split("\\s+");

                try {

                    if (parts.length != 2 ||
                        !game.play(type,
                            Integer.parseInt(parts[0]) - 1,
                            Integer.parseInt(parts[1]) - 1)) {

                        System.out.println(
                            "Invalid move. Try again."
                        );
                    }

                } catch (NumberFormatException e) {

                    System.out.println(
                        "Invalid move. Try again."
                    );
                }
            }

        } catch (InterruptedException e) {

            game.stopGame();
            Thread.currentThread().interrupt();
        }
    }
}
