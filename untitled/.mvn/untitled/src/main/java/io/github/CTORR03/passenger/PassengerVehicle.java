package io.github.CTORR03.passenger;

import io.github.CTORR03.Vehicle;
import io.github.CTORR03.VehicleTypes;

public abstract class PassengerVehicle extends Vehicle {
    private final Makes make;

    public PassengerVehicle(
            String vin,
            int manufactureYear,
            Makes make
    ) {
        super(
            vin,
            manufactureYear,
                VehicleTypes.PASSENGER
        );
        this.make = make;
    }
}
