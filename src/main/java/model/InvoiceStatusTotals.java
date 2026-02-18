package model;

public class InvoiceStatusTotals {
    private Double totalPaid;
    private Double totalConfirmed;
    private Double totalDrafs;

    public InvoiceStatusTotals() {
    }

    public InvoiceStatusTotals(Double totalPaid, Double totalConfirmed, Double totalDrafs) {
        this.totalPaid = totalPaid;
        this.totalConfirmed = totalConfirmed;
        this.totalDrafs = totalDrafs;
    }

    public Double getTotalPaid() {
        return totalPaid;
    }

    public void setTotalPaid(Double totalPaid) {
        this.totalPaid = totalPaid;
    }

    public Double getTotalConfirmed() {
        return totalConfirmed;
    }

    public void setTotalConfirmed(Double totalConfirmed) {
        this.totalConfirmed = totalConfirmed;
    }

    public Double getTotalDrafs() {
        return totalDrafs;
    }

    public void setTotalDrafs(Double totalDrafs) {
        this.totalDrafs = totalDrafs;
    }

    @Override
    public String toString() {
        return "InvoiceStatusTotals{" +
                "totalPaid=" + totalPaid +
                ", totalConfirmed=" + totalConfirmed +
                ", totalDrafs=" + totalDrafs +
                '}';
    }
}
