package ParkingLot.Strategy;

import ParkingLot.Model.Ticket;

public class HourBasisPayment implements PaymentStrategy{

    @Override
    public int payfee(Ticket ticket) {
       return 100;
    }
}
