package hu.mik.pte.prog5.MyFarm.mapper;


import hu.mik.pte.prog5.MyFarm.entity.Work;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class WorkRowMapper implements RowMapper<Work>
{

    @Override
    public Work mapRow(ResultSet rs, int rowNum) throws SQLException
    {
        return new Work(
                rs.getLong("id"),
                rs.getString("work_type"),
                rs.getString("created_by"),
                rs.getString("done_by"),
                rs.getObject("start_time", LocalDateTime.class),
                rs.getObject("end_time", LocalDateTime.class),
                rs.getLong("parcel_id"),
                rs.getLong("vehicle_id"),
                rs.getBoolean("done")

        );
    }




}

