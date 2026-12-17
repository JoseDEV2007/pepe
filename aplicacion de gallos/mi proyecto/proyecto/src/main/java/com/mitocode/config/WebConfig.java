package com.mitocode.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Ruta absoluta de la carpeta uploads
        String uploadPath = System.getProperty("user.dir") + "/uploads/";

        // Sirve cualquier archivo dentro de /uploads como recurso estático
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + uploadPath);

        // Para depuración: imprime la ruta usada
        System.out.println("Sirviendo archivos desde: " + uploadPath);
    }
}
