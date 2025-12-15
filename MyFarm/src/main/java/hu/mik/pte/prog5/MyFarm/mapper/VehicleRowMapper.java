package hu.mik.pte.prog5.MyFarm.mapper;

import hu.mik.pte.prog5.MyFarm.entity.Vehicle;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class VehicleRowMapper implements RowMapper<Vehicle>
{

    @Override
    public Vehicle mapRow(ResultSet rs, int rowNum) throws SQLException
    {
        return new Vehicle(
                rs.getLong("id"),
                rs.getString("brand"),
                rs.getString("model"),
                rs.getString("vehicle_type"),
                rs.getInt("year"),
                rs.getObject("purchase_date", LocalDate.class),
                rs.getObject("last_maintenance", LocalDate.class),
                rs.getBoolean("need_repair")
        );
    }
}

