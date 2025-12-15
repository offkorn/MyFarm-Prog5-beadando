package hu.mik.pte.prog5.MyFarm.controller;

import hu.mik.pte.prog5.MyFarm.dto.ParcelDTO;
import hu.mik.pte.prog5.MyFarm.service.ParcelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parcels")
@RequiredArgsConstructor
@Tag(name = "Parcel API", description = "Field parcels")
public class ParcelController
{
    private final ParcelService service;


    @Operation(summary = "List all parcels", description = "List every parcel from the database")
    @ApiResponse(responseCode = "200", description = "Successful operation")
    @GetMapping
    public List<ParcelDTO> findAll()
    {
        return service.findAll();
    }



    @Operation(summary = "Find parcel by ID", description = "Returns a parcel with the its ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Parcel found"),
            @ApiResponse(responseCode = "404", description = "Parcel not found")
    })
    @GetMapping("/{id}")
    public ParcelDTO findById(@PathVariable Long id)
    {
        return service.findById(id);
    }



    @Operation(summary = "Create a new parcel", description = "Adds a new parcel to the database")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Parcel created"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping
    public ParcelDTO save(@Valid @RequestBody ParcelDTO dto)
    {
        return service.save(dto);
    }



    @Operation(summary = "Delete parcel", description = "Deletes a parcel with the its ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Parcel deleted"),
            @ApiResponse(responseCode = "404", description = "Parcel not found")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        service.deleteById(id);
    }

    @PutMapping("/{id}")
    public ParcelDTO update(@PathVariable Long id, @Valid @RequestBody ParcelDTO dto) {
        return service.update(id, dto);
    }





}

