package hu.mik.pte.prog5.MyFarm.service;

import hu.mik.pte.prog5.MyFarm.dto.WorkDTO;
import hu.mik.pte.prog5.MyFarm.entity.Work;
import hu.mik.pte.prog5.MyFarm.exception.NotFoundException;
import hu.mik.pte.prog5.MyFarm.repository.WorkRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional      //Ha több DB művelet történik - rollback, ha hiba van
public class WorkService
{

    private final WorkRepository repository;
    private final ModelMapper modelMapper;

    public List<WorkDTO> findAll()
    {
        return repository.findAll()
                .stream()
                .map(w -> modelMapper.map(w, WorkDTO.class))
                .toList();
    }


    public WorkDTO save(WorkDTO dto)
    {
        Work entity = modelMapper.map(dto, Work.class);
        entity.setCreatedBy("");
        entity.setDoneBy("");
        entity.setDone(false);


        entity.setStartTime(LocalDateTime.now());
        entity.setEndTime(null);

        Work saved = repository.save(entity);
        return modelMapper.map(saved, WorkDTO.class);
    }


    public WorkDTO update(Long id, WorkDTO dto)
    {
        Work existing = repository.findById(id);
        if (existing == null)
        {
            throw new NotFoundException("Work with id " + id + " not found");
        }

        Work entity = modelMapper.map(dto, Work.class);
        entity.setId(id);

        Work saved = repository.update(entity);
        return modelMapper.map(saved, WorkDTO.class);
    }

    public WorkDTO findById(Long id)
    {
        Work work = repository.findById(id);
        if (work == null)
        {
            throw new NotFoundException("Work with id " + id + " not found");
        }
        return modelMapper.map(work, WorkDTO.class);
    }

    public void deleteById(Long id)
    {
        repository.deleteById(id);
    }

    public List<WorkDTO> findByActive()
    {
        return repository.findByDoneFalse()
                .stream()
                .map(w -> modelMapper.map(w, WorkDTO.class))
                .toList();
    }



    public Work findEntityById(Long id)
    {
        return repository.findById(id);
    }


    public void saveEntity(Work work)
    {
        repository.update(work);
    }


    public void completeWork(Long id, String username)
    {

        Work work = repository.findById(id);

        if (work == null)
        {
            throw new NotFoundException("Work not found with id: " + id);
        }

        work.setDone(true);
        work.setDoneBy(username);
        work.setEndTime(LocalDateTime.now());

        repository.update(work);
    }

}


