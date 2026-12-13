package com.example.lumio.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.lumio.models.SimulationResult;
import com.example.lumio.models.Device;
import com.example.lumio.services.DeviceService;
import com.example.lumio.services.SimulationService;

import lombok.RequiredArgsConstructor;

@RestController 
@RequiredArgsConstructor 
@RequestMapping("/api/simulation")
public class SimulationRestController {
    private final SimulationService simulationService;
    private final DeviceService deviceService;
    // private final Device device;

    @GetMapping ("/simulate/{deviceId}")
    public SimulationResult simulate(@PathVariable Long deviceId) {
        Device device = deviceService.getDeviceById(deviceId);
        return simulationService.simulate(device);

    }

    @PostMapping ("/simulate")
    public SimulationResult simulate(@RequestBody Device device) {
        return simulationService.simulate(device);
    }

    // http://localhost:8080/api/simulation/simulate/2 
}
