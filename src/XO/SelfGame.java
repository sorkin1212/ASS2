// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package XO;

public class SelfGame extends Game {

    @Override
    public Player[] createPlayers() {

        return new Player[] {

            new SelfPlayer(PlayerType.X, this),
            new SelfPlayer(PlayerType.O, this)
        };
    }
}