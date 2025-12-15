package hu.mik.pte.prog5.MyFarm.repository;

import hu.mik.pte.prog5.MyFarm.entity.Vehicle;
import java.util.List;

public interface VehicleRepository
{
    Vehicle save(Vehicle vehicle);
    List<Vehicle> findAll();
    Vehicle findById(Long id);
    void deleteById(Long id);
    void updateRepairStatus(Long id, boolean needRepair);
    void update(Vehicle vehicle);

}

