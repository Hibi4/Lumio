package com.example.lumio.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.lumio.models.Device;
import com.example.lumio.models.EnergyPrice;
import com.example.lumio.models.SimulationResult;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SimulationService {
    // private final SimulationResult simulationResult;

    // private final DeviceService deviceService;

    private final EnergyPriceService energyPriceService;

    public SimulationResult simulate(Device device) {
        List<EnergyPrice> prices = energyPriceService.getTodayPrices();
        if(device == null || device.getDuration() == null || device.getPowerKwh() == null) {
            throw new NullPointerException("Durée d'appareil invalide : " + 
                device.getDuration() + " ou puissance invalide"+ device.getPowerKwh());
        }
        int duration = device.getDuration();
        if (duration <= 0 || duration > prices.size()) {
            throw new IllegalArgumentException("Durée d'appareil invalide : " + duration);
        }
        double minCost = Double.MAX_VALUE;
        double maxCost = 0.0;
        int optimalStartHour = 0;
        double bestGreenPercentage = 0.0;
        for (int i = 0; i <= prices.size() - duration; i++) {
            double currentCost = 0.0;
            double currentGreenSum = 0.0;
            for (int j = i; j < i + duration; j++) {
                // if(minCost < maxCost) {
                currentCost += device.getPowerKwh() * prices.get(j).getPricePerKwh();
                currentGreenSum += prices.get(j).getRenewablePercentage();
                // }
            }
                // permet de trouver le meilleure créneau
                if (currentCost < minCost) {
                    minCost = currentCost;
                    optimalStartHour = prices.get(i).getTime().getHour();
                    bestGreenPercentage = currentGreenSum / duration;
                }
                // permet de trouver le pire créneau
                if (currentCost > maxCost) {
                    maxCost = currentCost;
                }
        }
        int optimalEndHour = optimalStartHour + duration;
        double savingsInEuros = maxCost - minCost;
        double savingsPercentage = (maxCost > 0) ? (savingsInEuros / maxCost) * 100.0 : 0.0;

        return new SimulationResult(
                device,
                optimalStartHour,
                optimalEndHour,
                roundDoubleValue(minCost),
                roundDoubleValue(maxCost),
                roundDoubleValue(savingsInEuros),
                roundDoubleValue(savingsPercentage),
                roundDoubleValue(bestGreenPercentage));
    }

    private double roundDoubleValue(double value) {
        return Math.round(value * 100.00) / 100.00;
    }
}
