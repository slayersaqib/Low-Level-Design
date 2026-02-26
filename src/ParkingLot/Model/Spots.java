package ParkingLot.Model;

public class Spots {
    private int id;
    private int floorId;
    private VechileType vechileSpot;
    private boolean isVacant;

    public boolean isVacant() {
        return isVacant;
    }

    public Spots(int id, int floorId, VechileType vechileSpot) {
        this.id = id;
        this.floorId = floorId;
        this.vechileSpot = vechileSpot;
        this.isVacant = true;
    }

    public void setVacant(boolean vacant) {
        isVacant = vacant;
    }

    public int getId() {
        return id;
    }

    public int getFloorId() {
        return floorId;
    }

    public VechileType getVechileSpot() {
        return vechileSpot;
    }
}
