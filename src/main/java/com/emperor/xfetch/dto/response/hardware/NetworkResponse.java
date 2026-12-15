package com.emperor.xfetch.dto.response.hardware;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class NetworkResponse {
    private String iconName;
    private String titleName;

    private String name;
    private String description;

    private String received;
    private String sent;
    private String collisions;

    private String macAddress;
    private String mtu;
    private String speed;
    private String connection;
}
