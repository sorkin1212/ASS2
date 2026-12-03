// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package stocks;

import java.security.InvalidParameterException;

public class StockServer {

    private int microsoftValue = 220;
    private int appleValue = 110;
    private int googleValue = 1512;

    public enum Stock {
        MICROSOFT,
        APPLE,
        GOOGLE
    }

    // Return the current stock value safely.
    public synchronized int GetStock(Stock stock) {
        switch (stock) {
            case MICROSOFT:
                return microsoftValue;

            case APPLE:
                return appleValue;

            case GOOGLE:
                return googleValue;

            default:
                throw new InvalidParameterException("no such stock type");
        }
    }

    // Update the selected stock value safely.
    public synchronized void UpdateStock(Stock stock, int value) {
        switch (stock) {
            case MICROSOFT:
                microsoftValue = value;
                break;

            case APPLE:
                appleValue = value;
                break;

            case GOOGLE:
                googleValue = value;
                break;

            default:
                throw new InvalidParameterException("no such stock type");
        }
    }
}