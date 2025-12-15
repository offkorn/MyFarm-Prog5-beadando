package hu.mik.pte.prog5.MyFarm.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Vehicle
{
    private Long id;
    private String brand;
    private String model;
    private String vehicleType;
    private Integer year;

    private LocalDate purchaseDate;
    private LocalDate lastMaintenance;

    private Boolean needRepair;
}

