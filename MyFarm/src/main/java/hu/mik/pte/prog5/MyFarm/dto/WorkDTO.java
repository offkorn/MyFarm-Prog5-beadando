package hu.mik.pte.prog5.MyFarm.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.security.Timestamp;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkDTO
{

    private Long id;

    @NotBlank
    private String workType;

    private String createdBy;
    private String doneBy;

    private LocalDateTime startTime;
    private LocalDateTime endTime;


    @NotNull
    private Long parcelId;

    @NotNull
    private Long vehicleId;


    private boolean done;

}

