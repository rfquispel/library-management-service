package com.cibertec.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class ApiRestProyectoApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ApiRestProyectoApplication.class, args);
        
        // Obtener configuración del archivo properties
        Environment env = context.getEnvironment();
        String appName = env.getProperty("spring.application.name", "API REST");
        String port = env.getProperty("server.port", "8080");
        String contextPath = env.getProperty("server.servlet.context-path", "");
        
        // Aplicación lista
        System.out.println(appName + " | Iniciada correctamente");
        System.out.println("Disponible en: http://localhost:" + port + contextPath);
    }

}