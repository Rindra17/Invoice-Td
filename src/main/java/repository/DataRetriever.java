package repository;

import database.DbConnection;
import model.EnumType;
import model.InvoiceStatusTotals;
import model.InvoiceTotal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
    private final DbConnection connection = new DbConnection();

    public List<InvoiceTotal> findInvoicesTotals() throws SQLException {
        String sql = """
                select i.id as id, i.customer_name as name, i.status as type, coalesce(sum(il.unit_price * il.quantity), 0) as total
                from invoice i
                         join invoice_line il on i.id = il.invoice_id
                group by i.id, i.customer_name
                order by i.id
                """;
        List<InvoiceTotal> invoiceTotals = new ArrayList<>();

        try (Connection conn = connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    InvoiceTotal invoiceTotal = new InvoiceTotal();
                    invoiceTotal.setId(rs.getInt("id"));
                    invoiceTotal.setCustomerName(rs.getString("name"));
                    invoiceTotal.setType(EnumType.valueOf(rs.getString("type")));
                    Double total = rs.getDouble("total");
                    invoiceTotal.setTotal(total);

                    invoiceTotals.add(invoiceTotal);
                }
            }
        }
        return invoiceTotals;
    }

    public List<InvoiceTotal> findConfirmedAndPaidInvoiceTotals() throws SQLException {
        String sql = """
                select i.id as id, i.customer_name as name, i.status as type, coalesce(sum(il.unit_price * il.quantity), 0) as total
                from invoice i
                         join invoice_line il on i.id = il.invoice_id
                where i.status = 'CONFIRMED'
                    or i.status = 'PAID'
                group by i.id, i.customer_name
                order by i.id
                """;
        List<InvoiceTotal> invoiceTotals = new ArrayList<>();

        try (Connection conn = connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    InvoiceTotal invoiceTotal = new InvoiceTotal();
                    invoiceTotal.setId(rs.getInt("id"));
                    invoiceTotal.setCustomerName(rs.getString("name"));
                    invoiceTotal.setType(EnumType.valueOf(rs.getString("type")));
                    Double total = rs.getDouble("total");
                    invoiceTotal.setTotal(total);

                    invoiceTotals.add(invoiceTotal);
                }
            }
        }
        return invoiceTotals;
    }

    public InvoiceStatusTotals computeStatusTotals() throws SQLException {
        String sql = """
                SELECT
                     SUM(CASE WHEN i.status = 'DRAFT'     THEN il.unit_price * il.quantity ELSE 0 END) AS draft,
                     SUM(CASE WHEN i.status = 'CONFIRMED' THEN il.unit_price * il.quantity ELSE 0 END) AS confirmed,
                     SUM(CASE WHEN i.status = 'PAID'      THEN il.unit_price * il.quantity ELSE 0 END) AS paid
                 FROM invoice i
                          JOIN invoice_line il ON i.id = il.invoice_id
                """;

        try (Connection conn = connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                InvoiceStatusTotals invoiceStatusTotals = new InvoiceStatusTotals();
                invoiceStatusTotals.setTotalDrafs(rs.getDouble("draft"));
                invoiceStatusTotals.setTotalConfirmed(rs.getDouble("confirmed"));
                invoiceStatusTotals.setTotalPaid(rs.getDouble("paid"));

                return invoiceStatusTotals;
            }
        }
    }

    public Double computeWeightedTurnover() throws SQLException {
        String sql = """
                 SELECT COALESCE(
                SUM((il.quantity * il.unit_price) * CASE
                                                            WHEN i.status = 'PAID' THEN 1.0
                                                            WHEN i.status = 'CONFIRMED' THEN 0.5
                                                            ELSE 0
                        END
                                ), 0) AS weightedTurnover
                 FROM invoice i
                          JOIN invoice_line il ON i.id = il.invoice_id
                 WHERE i.status IN ('PAID', 'CONFIRMED')
                """;

        try (Connection conn = connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();

                return rs.getDouble("weightedTurnover");
            }
        }
    }
}
