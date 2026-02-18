import model.InvoiceStatusTotals;
import model.InvoiceTaxSummary;
import model.InvoiceTotal;
import repository.DataRetriever;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.List;

public class main {
    public static void main() throws SQLException {
        DataRetriever dataRetriever = new DataRetriever();

        List<InvoiceTotal> totalList = dataRetriever.findInvoicesTotals();
        List<InvoiceTotal> confAndPaidList = dataRetriever.findConfirmedAndPaidInvoiceTotals();
        InvoiceStatusTotals invoiceStatusTotals = dataRetriever.computeStatusTotals();
        Double turnoverHt = dataRetriever.computeWeightedTurnover();
        List<InvoiceTaxSummary> taxList = dataRetriever.findInvoiceTaxSummaries();
        BigDecimal turnoverTtc = dataRetriever.computeWeightedTurnoverTtc();

        System.out.println("=== findInvoiceTotals ===");
        for (InvoiceTotal invoiceTotal : totalList) {
            System.out.println(invoiceTotal.getId() + " | " + invoiceTotal.getCustomerName() + " | " + invoiceTotal.getTotal());
        }

        System.out.println("\n=== findConfirmedAndPaidInvoiceTotals ===");
        for (InvoiceTotal invoiceTotal : confAndPaidList) {
            System.out.println(invoiceTotal.getId() + " | " + invoiceTotal.getCustomerName() + " | " + invoiceTotal.getType() + " | " + invoiceTotal.getTotal());
        }

        System.out.println("\n=== computeStatusTotals ===");
        System.out.println("total_paid = " + invoiceStatusTotals.getTotalPaid() +
                "\ntotal_confirmed = " + invoiceStatusTotals.getTotalConfirmed() +
                "\ntotal_draft = " + invoiceStatusTotals.getTotalDrafs());

        System.out.println("\n=== computeWeightedTurnover ===");
        System.out.println("total HT= " + turnoverHt);

        System.out.println("\n=== findInvoiceTaxSummaries ===");
        for (InvoiceTaxSummary taxSummary : taxList) {
            System.out.println(taxSummary.getId() + " | " +
                    "HT " + taxSummary.getExcludingTax() + " | " +
                    "TVA " + taxSummary.getVat() + " | " +
                    "TTC " + taxSummary.getIncludingTax());
        }

        System.out.println("\n=== computeWeightedTurnoverTtc ===");
        System.out.println("total TTC = " + turnoverTtc.setScale(2, RoundingMode.HALF_UP));
    }
}
