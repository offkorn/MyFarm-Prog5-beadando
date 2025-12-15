package hu.mik.pte.prog5.MyFarm.service;

import hu.mik.pte.prog5.MyFarm.dto.ParcelDTO;
import hu.mik.pte.prog5.MyFarm.entity.Parcel;
import hu.mik.pte.prog5.MyFarm.exception.NotFoundException;
import hu.mik.pte.prog5.MyFarm.repository.ParcelRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional      //Ha több DB művelet történik - rollback, ha hiba van
public class ParcelService
{

    private final ParcelRepository repository;
    private final ModelMapper modelMapper;

    public List<ParcelDTO> findAll()
    {
        return repository.findAll()
                .stream()
                .map(parcel -> modelMapper.map(parcel, ParcelDTO.class))
                .toList();
    }

    public ParcelDTO findById(Long id)
    {
        Parcel parcel = repository.findById(id);
        if (parcel == null)
        {
            throw new NotFoundException("Parcel with id " + id + " not found");
        }
        return modelMapper.map(parcel, ParcelDTO.class);
    }


    public ParcelDTO save(ParcelDTO dto)
    {
        Parcel entity = modelMapper.map(dto, Parcel.class);
        Parcel saved = repository.save(entity);
        return modelMapper.map(saved, ParcelDTO.class);
    }

    public void deleteById(Long id)
    {
        repository.deleteById(id);
    }

    public ParcelDTO update(Long id, ParcelDTO dto) {
        Parcel existing = repository.findById(id);
        if (existing == null) {
            throw new NotFoundException("Parcel not found: " + id);
        }

        existing.setName(dto.getName());
        existing.setCropType(dto.getCropType());
        existing.setAreaHa(dto.getAreaHa());

        Parcel saved = repository.update(existing);
        return modelMapper.map(saved, ParcelDTO.class);
    }






}





