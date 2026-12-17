package com.mitocode.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class RestConfig implements WebMvcConfigurer {

    /*// Configuración de CORS: quién puede consumir tu API
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // todos los endpoints
                .allowedOrigins("http://localhost:5197")
                // origen permitido (ej. Angular frontend)
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowCredentials(true);
    }
*/
    // Configuración de serialización JSON (ejemplo con Jackson)
    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule()); // soporte para fechas
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }

}
/*
@Configuration
public class RestConfig implements WebMvcConfigurer {

    // Configuración de CORS: quién puede consumir tu API
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // todos los endpoints
                .allowedOrigins("http://localhost:4200") // origen permitido (ej. Angular frontend)
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowCredentials(true);
    }

    // Configuración de serialización JSON (ejemplo con Jackson)
    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule()); // soporte para LocalDateTime
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }
}

*/