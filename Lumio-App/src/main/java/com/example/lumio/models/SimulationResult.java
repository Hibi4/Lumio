package com.example.lumio.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor 
@Data 
public class SimulationResult {
    private Device device;
    private Integer optimalStartHour;
    private Integer optimalEndHour;
    private Double optimalCost;
    private Double worstCost;
    private Double savingsInEuros;
    private Double savingsPercentage;
    private Double greenEnergyPercentage;
}

/*     1. L'appareil simulé : soit le nom (String deviceName), soit l'objet entier (Device device). 
    2. L'heure de départ recommandée : Integer optimalStartHour (ex: 13 pour 13h00) ou LocalDateTime. 
    3. L'heure de fin : Integer optimalEndHour (ex: 13h + 3h = 16). 
    4. Le coût optimal estimé : Double optimalCost (ex: 0.36 €). 
    5. Le coût au pire moment (heure de pointe) : Double worstCost (ex: 1.44 €). 
    6. L'économie en euros : Double savingsInEuros (ex: 1.08 €). 
    7. L'économie en pourcentage : Double savingsPercentage (ex: 75.0 %). 
    8. Le taux d'énergie renouvelable moyen du créneau : Double greenEnergyPercentage (ex: 90.0 %).  */
