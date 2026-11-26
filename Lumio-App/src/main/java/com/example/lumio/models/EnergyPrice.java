package com.example.lumio.models;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor 
@AllArgsConstructor 
@Data 
public class EnergyPrice {
    private Long id;
    private LocalDateTime time; // Peut-être remplacé par un entier de type Integer
    private Double pricePerKwh;
    // S'agit du taux d'énergie renouvelable se trouvant dans la zone
    private Double renewablePercentage;
    private boolean isPeakHour;
}
