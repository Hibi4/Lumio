package com.example.lumio.services;

import org.springframework.stereotype.Service;

import com.example.lumio.exceptions.ResourceNotFoundException;
import com.example.lumio.models.Device;
import java.util.ArrayList;
import java.util.List;

@Service
public class DeviceService {

    private final List<Device> devices = new ArrayList<>();

    public DeviceService() {
        // Ce constructeur ne s'exécute qu'une seule fois au démarrage de Spring
        devices.add(new Device(1L, "Lave-vaisselle", 1.2, 2, true, "dishwasher"));
        devices.add(new Device(2L, "Lave-linge", 1.2, 3, true, "local_laundry_service"));
        devices.add(new Device(3L, "Véhicule Électrique", 8.3, 4, true, "electric_car"));
        devices.add(new Device(4L, "chauffe-eau", 0.4, 3, true, "water_heater"));
    }

    public Device addDevice(Device device) {
        device.setId((long) devices.size() + 1);
        devices.add(device);
        return device;
    }

    public void updateDevice(Long id, Device device) {
        for (int i = 0; i < devices.size(); i++) {
            if (devices.get(i).getId().equals(id)) {
                devices.set(i, device);
                return;
            }
        }
    }

    /* public Device getDeviceById(Long id) {
        return devices.get(id);
    }*/
   public Device getDeviceById(Long id) {
    return devices.stream()
            .filter(device -> device.getId().equals(id)).findFirst()
            .orElseThrow(() -> new ResourceNotFoundException("Appareil introuvable avec l'id : " + id));
    } 

    public void deleteDevice(Long id) {
        devices.removeIf(device -> device.getId().equals(id));
    }
    

    public List<Device> getAllDevices() {
        /*
         * Lave-linge : ~0.9 kWh, durée de 2 heures, flexible, icône
         * "local_laundry_service".
         * Lave-vaisselle : ~1.2 kWh, durée de 2 heures, flexible, icône "dishwasher".
         * Véhicule Électrique (recharge) : ~25.0 kWh, durée de 4 ou 5 heures, flexible,
         * icône "directions_car" ou "electric_car".
         * Chauffe-eau / Pompe à chaleur : ~3.0 kWh, durée de 3 heures, flexible, icône
         * "water_heater" ou "heat_pump".
         */
        // new Device(1L, "Lave-vaisselle", 1.2, 2, true, "dishwasher")
        /*
         * devices.add(new Device(1L, "Lave-vaisselle", 1.2, 2, true, "dishwasher"));
         * devices.add(new Device(2L, "Lave-linge", 1.2, 3, true,
         * "local_laundry_service"));
         * devices.add(new Device(3L, "Véhicule Électrique", 8.3, 4, true,
         * "electrical car"));
         * devices.add(new Device(4L, "chauffe-eau", 0.4, 3, true, "water heater"));
         */
        return devices;
    }

}
