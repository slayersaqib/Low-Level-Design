package ParkingLot.Strategy;

import ParkingLot.Model.Floor;
import ParkingLot.Model.Spots;
import ParkingLot.Model.Vechile;

import java.util.List;

public class ClosestParking implements FillingStrategy{

    @Override
    public Spots getSpace(Vechile vechicle, List<Floor> listFloor) {
        for(int i=0;i< listFloor.size();i++){
            Floor floor = listFloor.get(i);
            for(int j=0;j<floor.getListSpots().size();j++){
                Spots spot = floor.getListSpots().get(j);
                if(vechicle.getVechileType().equals(spot.getVechileSpot()) && spot.isVacant()) return spot;
            }
        }
        return null;
    }
}
