package com.example.lumio.controller;
import com.example.lumio.models.EnergyPrice;
import com.example.lumio.services.EnergyPriceService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequiredArgsConstructor 
@RequestMapping("/api/prices")
public class EnergyPriceRestController {

    private final EnergyPriceService energyPriceService;

    @GetMapping("/today")
    public List<EnergyPrice> getPrices() {
        return energyPriceService.getTodayPrices();
    }
}

// localhost:8080/api/prices/today
