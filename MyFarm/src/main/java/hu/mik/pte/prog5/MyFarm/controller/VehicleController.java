package hu.mik.pte.prog5.MyFarm.controller;

import hu.mik.pte.prog5.MyFarm.dto.VehicleDTO;
import hu.mik.pte.prog5.MyFarm.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
@Tag(name = "Vehicle API", description = "Manage farm machinery and vehicles")
public class VehicleController
{

    private final VehicleService service;

    @Operation(summary = "List all vehicles")
    @ApiResponse(responseCode = "200", description = "Success")
    @GetMapping
    public List<VehicleDTO> findAll()
    {
        return service.findAll();
    }




    @Operation(summary = "Find vehicle by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicle found"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @GetMapping("/{id}")
    public VehicleDTO findById(@PathVariable Long id)
    {
        return service.findById(id);
    }




    @Operation(summary = "Create new vehicle")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Vehicle created"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping
    public VehicleDTO save(@Valid @RequestBody VehicleDTO dto)
    {
        return service.save(dto);
    }




    @Operation(summary = "Delete vehicle")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicle deleted"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        service.deleteById(id);
    }




    @Operation(summary = "Report vehicle issue", description = "Marks the vehicles needRepair status as true")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicle issue reported"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @PutMapping("/{id}/report")
    public void report(@PathVariable Long id)
    {
        service.reportIssue(id);
    }




    @Operation(summary = "Fix vehicle issue", description = "Marks the vehicles needRepair status as false")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicle changed to repaired"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @PutMapping("/{id}/fix")
    public void fix(@PathVariable Long id)
    {
        service.fixIssue(id);
    }




    //edit
    @Operation(summary = "Update vehicle")
    @PutMapping("/{id}/update")
    public VehicleDTO update(@PathVariable Long id, @Valid @RequestBody VehicleDTO dto)
    {
        dto.setId(id);
        return service.update(dto);
    }





}







