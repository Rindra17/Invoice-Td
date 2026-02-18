import repository.DataRetriever;

import java.sql.SQLException;

public class main {
    public static void main() throws SQLException {
        DataRetriever dataRetriever = new DataRetriever();

        System.out.println(dataRetriever.findConfirmedAndPaidInvoiceTotals());
    }
}
