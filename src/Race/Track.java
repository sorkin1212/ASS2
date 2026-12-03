// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package Race;

public class Track {

    private int finishedRacers = 0;

    // Assign a unique finishing position to each racer.
    public synchronized int finish() {
        finishedRacers++;
        return finishedRacers;
    }

    // Return the number of racers who finished the race.
    public synchronized int getFinishedRacers() {
        return finishedRacers;
    }
}