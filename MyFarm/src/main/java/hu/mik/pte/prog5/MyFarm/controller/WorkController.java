package hu.mik.pte.prog5.MyFarm.controller;

import hu.mik.pte.prog5.MyFarm.dto.WorkDTO;
import hu.mik.pte.prog5.MyFarm.entity.Work;
import hu.mik.pte.prog5.MyFarm.service.WorkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/works")
@RequiredArgsConstructor
@Tag(name = "Work API", description = "Manage farm work/jobs")
public class WorkController
{

    private final WorkService service;

    @Operation(summary = "List all added works/jobs")
    @ApiResponse(responseCode = "200", description = "Success")
    @GetMapping
    public List<WorkDTO> findAll()
    {
        return service.findAll();
    }


    @Operation(summary = "Find work entry by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Work found"),
            @ApiResponse(responseCode = "404", description = "Work not found")
    })
    @GetMapping("/{id}")
    public WorkDTO findById(@PathVariable Long id)
    {
        return service.findById(id);
    }


    @Operation(summary = "Create a new work entry")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Work created"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping
    public WorkDTO save(@Valid @RequestBody WorkDTO dto)
    {
        return service.save(dto);
    }



    @Operation(summary = "Delete work entry")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Work deleted"),
            @ApiResponse(responseCode = "404", description = "Work not found")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        service.deleteById(id);
    }


    @Operation(summary = "Update work entry")
    @PutMapping("/{id}")
    public WorkDTO update(@PathVariable Long id, @Valid @RequestBody WorkDTO dto)
    {
        return service.update(id, dto);
    }


    @GetMapping("/active")
    public List<WorkDTO> findByActive()
    {
        return service.findByActive();
    }


    @PutMapping("/{id}/done")
    public ResponseEntity<?> markWorkDone(
            @PathVariable Long id,
            Authentication auth
    )
    {
        service.completeWork(id, auth.getName());

        return ResponseEntity.ok().build();
    }






}


