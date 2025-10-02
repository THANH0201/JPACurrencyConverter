package entity;

import jakarta.persistence.*;


@Entity

public class Currency {
    @Id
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