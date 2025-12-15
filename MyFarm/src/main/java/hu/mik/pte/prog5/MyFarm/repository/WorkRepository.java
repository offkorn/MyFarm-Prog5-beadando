package hu.mik.pte.prog5.MyFarm.repository;

import hu.mik.pte.prog5.MyFarm.entity.Work;

import java.util.List;


public interface WorkRepository
{

    Work save(Work work);

    List<Work> findAll();

    Work findById(Long id);

    void deleteById(Long id);

    Work update(Work work);

    List<Work> findByDoneFalse();


}

