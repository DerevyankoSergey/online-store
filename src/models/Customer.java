package models;

public class Customer {
    private int id;
    private String name;
    private double purchasesSum;

    public Customer(int id, String name, double purchasesSum) {
        this.id = id;
        this.name = name;
        this.purchasesSum = purchasesSum;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPurchasesSum() { return purchasesSum; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPurchasesSum(double purchasesSum) { this.purchasesSum = purchasesSum; }

    @Override
    public String toString() {
        return "Customer{id=" + id + ", name='" + name + "', purchasesSum=" + purchasesSum + "}";
    }
}