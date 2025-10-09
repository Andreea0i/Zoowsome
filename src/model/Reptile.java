package model;

public class Reptile extends Animal {
    private Boolean laysEggs;

    public Reptile(int nrOfLegs, String name, Boolean laysEggs) {
        super(nrOfLegs, name);
        this.laysEggs = laysEggs;
    }
    public Reptile(){
        super(4, "Reptile Name");
        this.laysEggs = true;
    }

    public Boolean getLaysEggs() {
        return laysEggs;
    }

    public void setLaysEggs(Boolean laysEggs) {
        this.laysEggs = laysEggs;
    }
}
