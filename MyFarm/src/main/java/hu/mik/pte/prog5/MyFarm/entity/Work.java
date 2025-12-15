package hu.mik.pte.prog5.MyFarm.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Work
{
    private Long id;

    private String workType;

    private String createdBy;
    private String doneBy;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private Long parcelId;
    private Long vehicleId;

    private boolean done;
}

