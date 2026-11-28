package com.example.lumio.controller;

import com.example.lumio.services.DeviceService;
import com.example.lumio.models.Device;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController 
@RequiredArgsConstructor 
@RequestMapping("/api/devices")
public class DeviceController {

    private final DeviceService deviceServices;


    @GetMapping ("/usedDevices")
    public List<Device> getAllDevices() {
        return deviceServices.getAllDevices();
    }

    @PostMapping ("/add")
    public Device addDevice(@RequestBody Device device) {
    return deviceServices.addDevice(device);
}

    // http://localhost:8080/api/devices/usedDevices
    // http://localhost:8080/api/devices/add
}
