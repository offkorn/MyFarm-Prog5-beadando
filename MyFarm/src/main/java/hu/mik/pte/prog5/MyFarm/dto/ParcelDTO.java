package hu.mik.pte.prog5.MyFarm.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ParcelDTO
{

    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotBlank(message = "Crop type cannot be empty")
    private String cropType;

    @Min(value = 1, message = "Area must be >= 1")
    private double areaHa;

}

