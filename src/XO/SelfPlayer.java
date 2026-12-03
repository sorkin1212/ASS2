// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package XO;

public class SelfPlayer extends Player {

    public SelfPlayer(PlayerType type, Game game) {
        super(type, game);
    }

    @Override
    public void run() {

        try {

            while (!game.isFinished()) {

                // Wait 500 milliseconds before checking the turn.
                Thread.sleep(500);

                game.randomMove(type);
            }

        } catch (InterruptedException e) {

            game.stopGame();
            Thread.currentThread().interrupt();
        }
    }
}
