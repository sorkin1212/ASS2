// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package XO;

import java.util.Scanner;

public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        Scanner input = new Scanner(System.in);

        Game game;

        while (true) {

            System.out.println(
                "1 - Computer vs Computer; "
                + "2 - User vs Computer"
            );

            if (!input.hasNextLine()) {
                return;
            }

            String choice = input.nextLine().trim();

            if (choice.equals("1")) {

                game = new SelfGame();
                break;

            }

            if (choice.equals("2")) {

                game = new UserGame(input);
                break;
            }

            System.out.println("Invalid choice");
        }

        // Create and start both player threads.
        Player[] players = game.createPlayers();

        for (Player player : players) {
            player.start();
        }

        // Wait for both players to finish.
        for (Player player : players) {
            player.join();
        }

        // Print the final result.
        if (game.getWinner() != null) {

            System.out.println(
                "Winner: " + game.getWinner()
            );

        } else if (game.getFreeCells().isEmpty()) {

            System.out.println("Draw");

        } else {

            System.out.println("Game stopped");
        }
    }
}