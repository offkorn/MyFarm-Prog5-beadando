package hu.mik.pte.prog5.MyFarm.service;

import hu.mik.pte.prog5.MyFarm.dto.VehicleDTO;
import hu.mik.pte.prog5.MyFarm.entity.Vehicle;
import hu.mik.pte.prog5.MyFarm.exception.NotFoundException;
import hu.mik.pte.prog5.MyFarm.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional      //Ha több DB művelet történik - rollback, ha hiba van
public class VehicleService
{

    private final VehicleRepository repository;
    private final ModelMapper modelMapper;

    public List<VehicleDTO> findAll()
    {
        return repository.findAll()
                .stream()
                .map(v -> modelMapper.map(v, VehicleDTO.class))
                .toList();
    }

    public VehicleDTO save(VehicleDTO dto)
    {
        Vehicle entity = modelMapper.map(dto, Vehicle.class);
        Vehicle saved = repository.save(entity);
        return modelMapper.map(saved, VehicleDTO.class);
    }



    public VehicleDTO findById(Long id)
    {
        Vehicle vehicle = repository.findById(id);
        if (vehicle == null) {
            throw new NotFoundException("Vehicle with id " + id + " not found");
        }
        return modelMapper.map(vehicle, VehicleDTO.class);
    }


    public void deleteById(Long id) {repository.deleteById(id);}




    public void reportIssue(Long vehicleId)
    {
        repository.updateRepairStatus(vehicleId, true);
    }

    public void fixIssue(Long vehicleId)
    {
        repository.updateRepairStatus(vehicleId, false);
    }



    public VehicleDTO update(VehicleDTO dto)
    {
        Vehicle entity = modelMapper.map(dto, Vehicle.class);
        repository.update(entity);
        return modelMapper.map(entity, VehicleDTO.class);
    }


}

