package hu.mik.pte.prog5.MyFarm.mapper;

import hu.mik.pte.prog5.MyFarm.entity.Parcel;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ParcelRowMapper implements RowMapper<Parcel>
{

    @Override
    public Parcel mapRow(ResultSet rs, int rowNum) throws SQLException
    {
        return new Parcel(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getString("crop_type"),
                rs.getDouble("area_ha")
        );
    }
}

