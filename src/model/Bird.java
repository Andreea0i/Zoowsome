package model;

public class Bird extends Animal {
    private boolean migrates;
    private int avgFlightAltitude;

    public Bird(int nrOfLegs, String name, boolean migrates, int altitude) {
        super(nrOfLegs, name);
        this.migrates = migrates;
        this.avgFlightAltitude = altitude;
    }
    public Bird(){
        super(2, "Bird Name");
        this.migrates = true;
        this.avgFlightAltitude = 100;
    }

    public boolean getMigrates() {
        return migrates;
    }

    public void setMigrates(boolean migrates) {
        this.migrates = migrates;
    }

    public int getAvgFlightAltitude() {
        return avgFlightAltitude;
    }

    public void setAvgFlightAltitude(int avgFlightAltitude) {
        this.avgFlightAltitude = avgFlightAltitude;
    }

}
