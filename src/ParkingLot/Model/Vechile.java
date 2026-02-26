package ParkingLot.Model;

public class Vechile {
    private String license;
    private VechileType vechileType;

    public Vechile(String license, VechileType vechileType) {
        this.license = license;
        this.vechileType = vechileType;
    }

    public String getLicense() {
        return license;
    }

    public VechileType getVechileType() {
        return vechileType;
    }
}
