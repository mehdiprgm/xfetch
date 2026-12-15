package com.emperor.xfetch.dto.response.software;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SystemInformationResponse {
    private String iconName;
    private String titleName;

    private String name;
    private String architecture;
    private String kernel;

    private String hostName;
    private String username;
    private String homeDirectory;

    private String language;
    private String shell;
    private String uptime;


}
