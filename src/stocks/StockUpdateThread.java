// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package stocks;

import java.util.concurrent.ThreadLocalRandom;
import stocks.StockServer.Stock;

public class StockUpdateThread extends Thread {

    private final StockServer server;

    public StockUpdateThread(StockServer server) {
        this.server = server;
    }

    @Override
    public void run() {
        try {
            // Update all stocks 10 times.
            for (int i = 0; i < 10; i++) {

                synchronized (server) {

                    for (Stock stock : Stock.values()) {

                        // Generate a random value between 100 and 500.
                        int value = ThreadLocalRandom.current()
                                .nextInt(100, 501);

                        server.UpdateStock(stock, value);
                    }
                }

                // Wait one second before the next update.
                Thread.sleep(1000);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}