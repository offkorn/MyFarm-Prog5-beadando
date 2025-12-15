package hu.mik.pte.prog5.MyFarm.repository;


import hu.mik.pte.prog5.MyFarm.entity.Work;
import hu.mik.pte.prog5.MyFarm.mapper.WorkRowMapper;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class WorkRepositoryJdbc implements WorkRepository
{
    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedTemplate;
    private final SimpleJdbcInsert simpleJdbcInsert;



    public WorkRepositoryJdbc(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedTemplate)
    {
        this.jdbcTemplate = jdbcTemplate;
        this.namedTemplate = namedTemplate;
        this.simpleJdbcInsert = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("works")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public Work save(Work work)
    {
        Map<String, Object> params = new HashMap<>();
        params.put("work_type", work.getWorkType());
        params.put("created_by", work.getCreatedBy());
        params.put("done_by", work.getDoneBy());
        params.put("start_time", work.getStartTime());
        params.put("end_time", work.getEndTime());
        params.put("parcel_id", work.getParcelId());
        params.put("vehicle_id", work.getVehicleId());
        params.put("done", work.isDone());

        Long id = simpleJdbcInsert.executeAndReturnKey(params).longValue();

        work.setId(id);

        return work;
    }


    @Override
    public List<Work> findAll()
    {
        return jdbcTemplate.query(
                "SELECT * FROM works",
                new WorkRowMapper()
        );
    }

    @Override
    public Work findById(Long id)
    {
        String sql = "SELECT * FROM works WHERE id = :id";
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);

        try
        {
            return namedTemplate.queryForObject(sql, params, new WorkRowMapper());
        }
        catch (EmptyResultDataAccessException e)
        {
            return null;
        }
    }


    @Override
    public void deleteById(Long id)
    {
        jdbcTemplate.update("DELETE FROM works WHERE id = ?", id);
    }


    @Override
    public Work update(Work work)
    {
        jdbcTemplate.update("""
        UPDATE works SET
            work_type = ?,
            created_by = ?,
            done_by = ?,
            start_time = ?,
            end_time = ?,
            parcel_id = ?,
            vehicle_id = ?,
            done = ?
        WHERE id = ?
    """,
                work.getWorkType(),
                work.getCreatedBy(),
                work.getDoneBy(),
                work.getStartTime(),
                work.getEndTime(),
                work.getParcelId(),
                work.getVehicleId(),
                work.isDone(),
                work.getId()
        );

        return work;
    }



    @Override
    public List<Work> findByDoneFalse()
    {
        return jdbcTemplate.query(
                "SELECT * FROM works WHERE done = false",
                new WorkRowMapper()
        );
    }


}

