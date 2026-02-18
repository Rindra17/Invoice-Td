package model;

public class InvoiceTaxSummary {
    private Integer id;
    private Double excludingTax;
    private Double vat;
    private Double includingTax;

    public InvoiceTaxSummary() {
    }

    public InvoiceTaxSummary(Integer id, Double excludingTax, Double vat, Double includingTax) {
        this.id = id;
        this.excludingTax = excludingTax;
        this.vat = vat;
        this.includingTax = includingTax;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getExcludingTax() {
        return excludingTax;
    }

    public void setExcludingTax(Double excludingTax) {
        this.excludingTax = excludingTax;
    }

    public Double getVat() {
        return vat;
    }

    public void setVat(Double vat) {
        this.vat = vat;
    }

    public Double getIncludingTax() {
        return includingTax;
    }

    public void setIncludingTax(Double includingTax) {
        this.includingTax = includingTax;
    }

    @Override
    public String toString() {
        return "InvoiceTaxSummary{" +
                "id=" + id +
                ", excludingTax=" + excludingTax +
                ", vat=" + vat +
                ", includingTax=" + includingTax +
                '}';
    }
}
