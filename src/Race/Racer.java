// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package Race;

public class Racer implements Runnable {

    private static int globalId = 1;

    private final int id;
    private final int speed;
    private final Track track;

    // Generate a unique ID for each racer.
    private static synchronized int nextId() {
        return globalId++;
    }

    // Initialize the racer.
    public Racer(int speed, Track track) {

        if (speed < 1 || speed > 10) {
            System.err.println(
                "Error: speed must be between 1 and 10"
            );

            throw new IllegalArgumentException("Invalid speed");
        }

        this.speed = speed;
        this.track = track;
        this.id = nextId();
    }

    // Return the correct suffix for the finishing position.
    private String ordinal(int place) {

        if (place == 1) {
            return "1st";
        }

        if (place == 2) {
            return "2nd";
        }

        if (place == 3) {
            return "3rd";
        }

        return place + "th";
    }

    // Simulate a 100-meter race.
    public void go() {

        Thread.currentThread().setPriority(speed);

        for (int i = 1; i <= 100; i++) {

            System.out.println(
                "Runner " + id + " ran " + i + " meters"
            );
        }

        // Receive a unique finishing position.
        int place = track.finish();

        System.out.println(
            "Runner " + id + " finished " + ordinal(place)
        );
    }

    @Override
    public void run() {
        go();
    }
}