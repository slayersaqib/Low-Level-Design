package ParkingLot.Model;

import java.util.ArrayList;
import java.util.List;

public class Floor {
    private int floordId;
    private List<Spots> listSpots;

    public Floor(int floordId) {
        this.floordId = floordId;
        listSpots = new ArrayList<>();
    }

    public void addSpot(Spots spot){
        listSpots.add(spot);
    }

    public int getFloordId() {
        return floordId;
    }

    public List<Spots> getListSpots() {
        return listSpots;
    }

}
