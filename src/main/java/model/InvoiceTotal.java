package model;

public class InvoiceTotal {
    private Integer id;
    private String customerName;
    private EnumType type;
    private Double total;

    public InvoiceTotal() { }

    public InvoiceTotal(Integer id, String customerName, EnumType type, Double total) {
        this.id = id;
        this.customerName = customerName;
        this.type = type;
        this.total = total;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public EnumType getType() {
        return type;
    }

    public void setType(EnumType type) {
        this.type = type;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "InvoiceTotal{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", type=" + type +
                ",  total=" + total +
                '}';
    }
}
