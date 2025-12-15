package hu.mik.pte.prog5.MyFarm.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Parcel
    {
        private Long id;
        private String name;
        private String cropType;
        private double areaHa;
    }

