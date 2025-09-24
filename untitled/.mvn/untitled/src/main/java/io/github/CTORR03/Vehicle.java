package io.github.CTORR03;

public class Vehicle {
    private final String vin;
    private final int manufactureYear;
    private final VehicleTypes vehicleType;

    public Vehicle(String vin, int manufactureYear, VehicleTypes)

    public abstract class Vehicle{

    }

    public String getVin(){
        return vin;
    }

    public int getManufactureYear(){
        return manufactureYear;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Vehicle Information\n");
        sb.append("\t").append("VIN: ").append(vin).append("\n");
        sb.append("\t").append("Manufacture Year: ").append(vehicleType).append("\n");
        return sb.toString();
    }
}
