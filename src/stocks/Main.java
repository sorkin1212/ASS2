// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package stocks;

import stocks.StockServer.Stock;

public class Main {

    public static void main(String[] args) {

        // Create the shared stock server.
        StockServer server = new StockServer();

        // Create three stock reader threads.
        StockReadThread reader1 =
                new StockReadThread("Tami Tan", server, Stock.MICROSOFT);

        StockReadThread reader2 =
                new StockReadThread("Tim Seruli", server, Stock.APPLE);

        StockReadThread reader3 =
                new StockReadThread("Sima Didas", server, Stock.GOOGLE);

        // Create the stock updater thread.
        StockUpdateThread updater =
                new StockUpdateThread(server);

        // Start all four threads.
        reader1.start();
        reader2.start();
        reader3.start();
        updater.start();
    }
}
