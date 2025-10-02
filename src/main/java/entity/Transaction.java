package entity;

import jakarta.persistence.*;

@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;

    @ManyToOne
    private Currency source;

    @ManyToOne
    private Currency target;

    private double amount;
    private double sourceRate;
    private double targetRate;

    public Transaction() {}

    public Transaction(Currency source, double sourceRate, Currency target, double targetRate, double amount) {
        this.source = source;
        this.target = target;
        this.amount = amount;
        this.sourceRate = sourceRate;
        this.targetRate = targetRate;
    }
    public int getId() {
        return Id;
    }
    public void setId(int id) {
        Id = id;
    }
    public Currency getSource() {
        return source;
    }
    public void setSource(Currency source) {
        this.source = source;
    }
    public Currency getTarget() {
        return target;
    }
    public void setTarget(Currency target) {
        this.target = target;
    }
    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public double getSourceRate() {
        return sourceRate;
    }
    public void setSourceRate(double sourceRate) {
        this.sourceRate = sourceRate;
    }
    public double getTargetRate() {
        return targetRate;
    }
    public void setTargetRate(double targetRate) {
        this.targetRate = targetRate;
    }
    @Override
    public String toString() {
        return amount + " " + source + sourceRate + " " + target  + " " + targetRate;
    }
}
