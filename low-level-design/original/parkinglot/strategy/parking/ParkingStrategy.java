package original.parkinglot.strategy.parking;


import original.parkinglot.entities.ParkingFloor;
import original.parkinglot.entities.ParkingSpot;
import original.parkinglot.vehicle.Vehicle;

import java.util.List;
import java.util.Optional;

public interface ParkingStrategy {
    Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle);
}
