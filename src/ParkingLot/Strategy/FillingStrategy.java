package ParkingLot.Strategy;

import ParkingLot.Model.Floor;
import ParkingLot.Model.Spots;
import ParkingLot.Model.Vechile;

import java.util.List;

public interface FillingStrategy {
    Spots getSpace(Vechile vechicle, List<Floor> listFloor);
}
