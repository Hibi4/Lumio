package com.example.lumio.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@NoArgsConstructor 
@AllArgsConstructor 
@Data 

public class UserProfile {
    private Long Id;
    private String fullName;
    private String email;
    private ContractType contractType;
    private String region;
    private boolean hasSolarPanels;
    private List<Device> devices;
    private Double totalSavings;
    private Integer lumioScore;
}
