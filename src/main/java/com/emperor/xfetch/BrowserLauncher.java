package com.emperor.xfetch;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.web.server.context.WebServerApplicationContext;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class BrowserLauncher {

    @EventListener(ApplicationReadyEvent.class)
    public void openBrowser(ApplicationReadyEvent event) throws IOException {
        if (!(event.getApplicationContext() instanceof WebServerApplicationContext context)) {
            return;
        }

        int port = context.getWebServer().getPort();

        String url = "http://127.0.0.1:" + port;

        new ProcessBuilder("xdg-open", url).start();
    }
}