package com.example.lumio.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor 
@AllArgsConstructor 
@Data 

public class Device {
    private Long id;
    private String name;
    private Double powerKwh;
    private Integer duration;
    // 
    private boolean isFlexible;
    private String icon;
}
