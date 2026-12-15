package com.emperor.xfetch.dto.response.hardware;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MotherboardResponse {
    private String iconName;
    private String titleName;

    private String manufacturer;
    private String modelVersion;
    private String serialNumber;
}
