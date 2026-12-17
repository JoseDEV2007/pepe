package com.mitocode.service.impl;

import com.mitocode.service.ICorreoService;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@Service
public class CorreoServiceImpl implements ICorreoService {

    private static final String BREVO_API_URL = "https://api.brevo.com/v3/smtp/email";
    private static final String REMITENTE_NOMBRE = "Galpón Hurtado";
    private static final String DEFAULT_SENDER_EMAIL = "josehuza2008@gmail.com";

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    private final String apiKey = System.getenv().getOrDefault("BREVO_API_KEY", "").trim();
    private final String correoRemitente = System.getenv()
            .getOrDefault("BREVO_SENDER_EMAIL", DEFAULT_SENDER_EMAIL)
            .trim();

    @Override
    public boolean enviarCodigo(String correo, String codigo) {
        if (apiKey.isBlank()) {
            System.out.println("Falta configurar la variable de entorno BREVO_API_KEY");
            return false;
        }

        if (correo == null || correo.isBlank() || codigo == null || codigo.isBlank()) {
            System.out.println("El correo destinatario o el código de recuperación están vacíos");
            return false;
        }

        String remitenteSeguro = escaparJson(correoRemitente);
        String destinoSeguro = escaparJson(correo.trim());
        String codigoSeguro = escaparJson(codigo.trim());

        String htmlContent = """
                <div style='font-family:Arial,sans-serif'>
                    <h2>Recuperación de contraseña</h2>
                    <p>Has solicitado recuperar tu contraseña.</p>
                    <p>Tu código de recuperación es:</p>
                    <h1 style='font-size:36px;letter-spacing:8px'>%s</h1>
                    <p>Este código es válido durante <b>10 minutos</b>.</p>
                    <p>Si tú no solicitaste este código, puedes ignorar este mensaje.</p>
                </div>
                """.formatted(codigoSeguro).replace("\n", "");

        String json = """
                {
                    "sender": {
                        "name": "%s",
                        "email": "%s"
                    },
                    "to": [
                        {
                            "email": "%s"
                        }
                    ],
                    "subject": "Código de recuperación - Galpón Hurtado",
                    "htmlContent": "%s"
                }
                """.formatted(escaparJson(REMITENTE_NOMBRE), remitenteSeguro, destinoSeguro, htmlContent);

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BREVO_API_URL))
                    .timeout(Duration.ofSeconds(15))
                    .header("accept", "application/json")
                    .header("api-key", apiKey)
                    .header("content-type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            System.out.println("=================================");
            System.out.println("RESPUESTA SERVICIO DE CORREO");
            System.out.println("Estado HTTP: " + response.statusCode());
            System.out.println("Respuesta: " + response.body());
            System.out.println("=================================");

            return response.statusCode() >= 200 && response.statusCode() < 300;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("ENVÍO DE CORREO INTERRUMPIDO");
            return false;
        } catch (Exception e) {
            System.out.println("ERROR ENVIANDO CORREO: " + e.getMessage());
            return false;
        }
    }

    private String escaparJson(String valor) {
        return valor
                .replace("\\", "\\\\")
                .replace("\"", "\\\"");
    }
}