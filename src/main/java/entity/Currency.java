package entity;

import jakarta.persistence.*;

@Entity
@Table(name="currency")
public class Currency {

    @Id
    /*
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    @Column(name="currency_name")
    private String name;
    @Column(name="currency_rate")
    private(name="rate");
     */
    private String abbreviation;
    private String name;
    private double rate;

    public Currency(String abbreviation, String name, double rate) {
        super();
        this.abbreviation = abbreviation;
        this.name = name;
        this.rate = rate;
    }

    // This is needed for JPA
    public Currency() {
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }
    @Override
    public String toString() {
        return abbreviation + " - " + name;
    }




}