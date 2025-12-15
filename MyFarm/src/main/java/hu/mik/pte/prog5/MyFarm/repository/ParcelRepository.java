package hu.mik.pte.prog5.MyFarm.repository;

import hu.mik.pte.prog5.MyFarm.entity.Parcel;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface ParcelRepository
{
    List<Parcel> findAll();
    Parcel findById(Long id);
    Parcel save(Parcel parcel);
    void deleteById(Long id);

    Parcel update(Parcel parcel);

}

