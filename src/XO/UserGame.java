// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package XO;

import java.util.Scanner;

public class UserGame extends Game {

    private final Scanner input;

    public UserGame(Scanner input) {
        this.input = input;
    }

    @Override
    public Player[] createPlayers() {

        return new Player[] {

            new UserPlayer(PlayerType.X, this, input),
            new SelfPlayer(PlayerType.O, this)
        };
    }
}