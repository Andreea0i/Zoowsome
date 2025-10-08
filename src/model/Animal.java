package model;

public class Animal {
    private int nrOfLegs;
    private String name;

    public Animal(int nrOfLegs, String name) {
        this.nrOfLegs = nrOfLegs;
        this.name = name;
    }
    public Animal() {
        this.nrOfLegs = 0;
        this.name = "";
    }

    public int getNrOfLegs() {
        return nrOfLegs;
    }

    public void setNrOfLegs(int nrOfLegs) {
        this.nrOfLegs = nrOfLegs;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
