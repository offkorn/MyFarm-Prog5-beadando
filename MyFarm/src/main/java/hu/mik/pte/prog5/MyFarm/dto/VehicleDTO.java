package hu.mik.pte.prog5.MyFarm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VehicleDTO
{

    private Long id;

    @NotBlank(message = "Brand cannot be empty")
    private String brand;

    @NotBlank(message = "Model cannot be empty")
    private String model;

    @NotBlank(message = "Vehicle type cannot be empty")
    private String vehicleType;

    @NotNull
    private Integer year;


    private LocalDate purchaseDate;


    private LocalDate lastMaintenance;

    private Boolean needRepair;

}
