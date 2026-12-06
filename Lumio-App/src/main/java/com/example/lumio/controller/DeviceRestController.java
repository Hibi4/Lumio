package com.example.lumio.controller;

import com.example.lumio.services.DeviceService;
import com.example.lumio.models.Device;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController 
@RequiredArgsConstructor 
@RequestMapping("/api/devices")
public class DeviceRestController {

    private final DeviceService deviceServices;


    @GetMapping ("/usedDevices")
    public List<Device> getAllDevices() {
        return deviceServices.getAllDevices();
    }

    @GetMapping ("/{id}")
    public void getDeviceById(@PathVariable Long id) {
        deviceServices.getDeviceById(id);
    }

    @PutMapping ("/devices/{deviceId}") 
    public void updateDevice(@PathVariable Long id, @RequestBody Device device) {
        device.setId(id);
        deviceServices.updateDevice(id, device);
    }

    @DeleteMapping ("/devices/{id}")
    public void delete(@PathVariable Long id) {
        deviceServices.deleteDevice(id);
    }

    @PostMapping ("/add")
    public Device addDevice(@RequestBody Device device) {
    return deviceServices.addDevice(device);
}

    // http://localhost:8080/api/devices/usedDevices    
    // http://localhost:8080/api/devices/add
}
