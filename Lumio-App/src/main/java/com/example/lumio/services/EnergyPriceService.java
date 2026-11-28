package com.example.lumio.services;

import com.example.lumio.models.EnergyPrice;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class EnergyPriceService {
    public List<EnergyPrice> getTodayPrices() {
        List<EnergyPrice> prices = new ArrayList<>();

        for (int i = 0; i < 24; i++) {
            EnergyPrice e = new EnergyPrice();
            // quelle valeur pour l'ID
            e.setId((long) (i + 1));
            // prends la date d'aujourd'hui à l'heure i:00:00
            e.setTime(LocalDate.now().atTime(i, 0));
            if (i >= 0 && i < 7) {
                // prix = 0.12
                e.setPricePerKwh(0.12);
                e.setPeakHour(false);
                e.setRenewablePercentage(0.0);
                // chanmps compris entre 7 et 9 heures
            } else if (i >= 7 && i < 13) {
                // prix = 0.12
                // quelle valeur pour l'ID
                // e.setId((long) (i + 1));
                // prends la date d'aujourd'hui à l'heure i:00:00
                // e.setTime(LocalDate.now().atTime(i, 0));
                e.setPricePerKwh(0.35);
                e.setPeakHour(true);
                e.setRenewablePercentage(15.0);
                // champs compris entre 12 et 16 heures
            } else if (i >= 12 && i < 18) {
                // prix = 0.12
                // quelle valeur pour l'ID
                // e.setId((long) (i + 1));
                // prends la date d'aujourd'hui à l'heure i:00:00
                // e.setTime(LocalDate.now().atTime(i, 0));
                // prix reflète le cas d'un fort ensoleillement
                e.setPricePerKwh(0.10);
                e.setPeakHour(false);
                e.setRenewablePercentage(90.0);
                // champs compris entre 18 et 21 heures
            } else {
                if (i >= 18 && i < 22) {
                    // prix = 0.12
                    // quelle valeur pour l'ID
                    // e.setId((long) (i + 1));
                    // prends la date d'aujourd'hui à l'heure i:00:00
                    // e.setTime(LocalDate.now().atTime(i, 0));
                    e.setPricePerKwh(0.40);
                    e.setPeakHour(true);
                    e.setRenewablePercentage(10.0);
                } else {
                    // l'heure se situe entre 22 et 24 heures
                    // e.setId((long) (i + 1));
                    // prends la date d'aujourd'hui à l'heure i:00:00
                    // e.setTime(LocalDate.now().atTime(i, 0));
                    e.setPricePerKwh(0.15);
                    e.setPeakHour(false);
                    e.setRenewablePercentage(0.0);
                }
            }
            prices.add(e);
        }

        return prices;
    }
}
