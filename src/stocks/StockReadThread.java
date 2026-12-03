// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package stocks;

import java.util.concurrent.ThreadLocalRandom;
import stocks.StockServer.Stock;

public class StockReadThread extends Thread {

    private final StockServer server;
    private final Stock stock;

    public StockReadThread(String name, StockServer server, Stock stock) {
        super(name);
        this.server = server;
        this.stock = stock;
    }

    @Override
    public void run() {
        try {
            // Read the stock value 10 times.
            for (int i = 0; i < 10; i++) {

                int value = server.GetStock(stock);

                String label = stock.name().substring(0, 1)
                        + stock.name().substring(1)
                        .toLowerCase(java.util.Locale.ROOT);

                System.out.println("Name: " + getName()
                        + ", " + label + " Stock: "
                        + value + " USD");

                // Sleep for a random time between 1 and 3 seconds.
                Thread.sleep(
                    ThreadLocalRandom.current().nextInt(1000, 3001)
                );
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}