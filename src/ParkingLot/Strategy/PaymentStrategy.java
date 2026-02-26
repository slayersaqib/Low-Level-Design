package ParkingLot.Strategy;

import ParkingLot.Model.Ticket;

public interface PaymentStrategy {
    int payfee(Ticket ticket);
}
