package hu.mik.pte.prog5.MyFarm.repository;

import hu.mik.pte.prog5.MyFarm.entity.Vehicle;
import hu.mik.pte.prog5.MyFarm.mapper.VehicleRowMapper;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class VehicleRepositoryJdbc implements VehicleRepository
{

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedTemplate;
    private final SimpleJdbcInsert simpleJdbcInsert;


    public VehicleRepositoryJdbc(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.namedTemplate = namedTemplate;

        this.simpleJdbcInsert = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("vehicles")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public Vehicle save(Vehicle vehicle)
    {

        Map<String, Object> params = new HashMap<>();
        params.put("brand", vehicle.getBrand());
        params.put("model", vehicle.getModel());
        params.put("vehicle_type", vehicle.getVehicleType());
        params.put("year", vehicle.getYear());
        params.put("purchase_date", vehicle.getPurchaseDate());
        params.put("last_maintenance", vehicle.getLastMaintenance());
        params.put("need_repair", vehicle.getNeedRepair());

        Long id = simpleJdbcInsert.executeAndReturnKey(params).longValue();
        vehicle.setId(id);

        return vehicle;

    }


    @Override
    public List<Vehicle> findAll()
    {
        return jdbcTemplate.query(
                "SELECT * FROM vehicles",
                new VehicleRowMapper()
        );
    }

    @Override
    public Vehicle findById(Long id)
    {
        String sql = "SELECT * FROM vehicles WHERE id = :id";

        Map<String, Object> params = new HashMap<>();
        params.put("id", id);

        try
        {
            return namedTemplate.queryForObject(sql, params, new VehicleRowMapper());
        }
        catch (EmptyResultDataAccessException e)
        {
            return null;
        }
    }

    @Override
    public void deleteById(Long id)
    {
        jdbcTemplate.update("DELETE FROM vehicles WHERE id = ?", id);
    }


    @Override
    public void updateRepairStatus(Long id, boolean needRepair)
    {
        jdbcTemplate.update(
                "UPDATE vehicles SET need_repair = ? WHERE id = ?",
                needRepair,
                id
        );
    }


    @Override
    public void update(Vehicle vehicle)
    {
        String sql = "UPDATE vehicles SET " +
                "brand = ?, " +
                "model = ?, " +
                "vehicle_type = ?, " +
                "year = ?, " +
                "purchase_date = ?, " +
                "last_maintenance = ?, " +
                "need_repair = ? " +
                "WHERE id = ?";


        jdbcTemplate.update(sql,
                vehicle.getBrand(),
                vehicle.getModel(),
                vehicle.getVehicleType(),
                vehicle.getYear(),
                vehicle.getPurchaseDate(),
                vehicle.getLastMaintenance(),
                vehicle.getNeedRepair(),
                vehicle.getId()
        );

    }






}

