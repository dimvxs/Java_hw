package com.dimvxs.list;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class MvcApplication {

    public static void main(String[] args) {
        SpringApplication.run(MvcApplication.class, args); // запуск Spring Boot приложения
    }

}

// Автооткрытие браузера после запуска приложения
@Component
class BrowserLauncher {

    @EventListener(ApplicationReadyEvent.class) // слушаем событие, когда приложение полностью готово
    public void launchBrowser() {
        System.setProperty("java.awt.headless", "false"); // отключаем headless-режим (для работы Desktop)
        var desktop = Desktop.getDesktop();
        try {
            desktop.browse(new URI("http://localhost:8080/contacts")); // открываем браузер по адресу приложения
        } catch (IOException | URISyntaxException e) {
            // игнорируем ошибки, если браузер не удалось открыть
        }
    }
}
