package model;

public class Aquatic extends Animal {
    private int avgSwimDepth;
    private WaterType waterType;
    public enum WaterType {SALT, FRESH}

    public Aquatic(int nrOfLegs, String name, int avgSwimDepth, WaterType type) {
        super(nrOfLegs, name);
        this.avgSwimDepth = avgSwimDepth;
        this.waterType = type;
    }
    public Aquatic(){
        super(0 , "Aquatic name");
        this.avgSwimDepth = 100;
        this.waterType = WaterType.SALT;
    }

    public int getAvgSwimDepth() {
        return avgSwimDepth;
    }

    public void setAvgSwimDepth(int avgSwimDepth) {
        this.avgSwimDepth = avgSwimDepth;
    }

    public WaterType getWaterType() {
        return waterType;
    }

    public void setWaterType(WaterType waterType) {
        this.waterType = waterType;
    }
}
