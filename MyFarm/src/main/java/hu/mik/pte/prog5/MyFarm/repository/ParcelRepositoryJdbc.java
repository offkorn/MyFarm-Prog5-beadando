package hu.mik.pte.prog5.MyFarm.repository;

import hu.mik.pte.prog5.MyFarm.entity.Parcel;
import hu.mik.pte.prog5.MyFarm.mapper.ParcelRowMapper;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ParcelRepositoryJdbc implements ParcelRepository
{

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedTemplate;
    private final SimpleJdbcInsert simpleJdbcInsert;

    public ParcelRepositoryJdbc(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.namedTemplate = namedTemplate;

        this.simpleJdbcInsert = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("parcels")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public Parcel save(Parcel parcel)
    {

        // parameter map
        Map<String, Object> params = new HashMap<>();
        params.put("name", parcel.getName());
        params.put("crop_type", parcel.getCropType());
        params.put("area_ha", parcel.getAreaHa());

        Long id = simpleJdbcInsert.executeAndReturnKey(params).longValue();
        parcel.setId(id);

        return parcel;
    }

    @Override
    public List<Parcel> findAll()
    {
        return jdbcTemplate.query("SELECT id, name, crop_type, area_ha FROM parcels",
                new ParcelRowMapper()
        );
    }

    @Override
    public Parcel findById(Long id)
    {
        String sql = "SELECT * FROM parcels WHERE id = :id";

        Map<String, Object> params = new HashMap<>();
        params.put("id", id);

        try
        {
            return namedTemplate.queryForObject(sql, params, new ParcelRowMapper());
        } catch (EmptyResultDataAccessException e)
        {
            return null;
        }
    }

    @Override
    public void deleteById(Long id)
    {
        jdbcTemplate.update("DELETE FROM parcels WHERE id = ?", id);
    }


    @Override
    public Parcel update(Parcel p)
    {
        String sql = """
        UPDATE parcels SET
            name = ?,
            crop_type = ?,
            area_ha = ?
        WHERE id = ?
        """;

        jdbcTemplate.update(sql,
                p.getName(),
                p.getCropType(),
                p.getAreaHa(),
                p.getId()
        );

        return p;
    }

}
