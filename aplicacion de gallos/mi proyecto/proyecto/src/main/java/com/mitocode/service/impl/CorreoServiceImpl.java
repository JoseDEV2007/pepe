package com.mitocode.service.impl;

import com.mitocode.service.ICorreoService;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class CorreoServiceImpl implements ICorreoService {

    private final HttpClient httpClient = HttpClient.newHttpClient();

    // ============================================================
    // CONFIGURACIÓN BREVO (DESDE VARIABLES DE ENTORNO)
    // ============================================================

    private final String API_KEY =
            System.getenv().getOrDefault("BREVO_API_KEY", "");

    private final String CORREO_REMITENTE =
            System.getenv().getOrDefault("BREVO_SENDER_EMAIL", "josehuza2008@gmail.com");

    private final String URL_API =
            "https://api.brevo.com/v3/smtp/email";


    // ============================================================
    // ENVIAR CÓDIGO DE RECUPERACIÓN
    // ============================================================

    @Override
    public boolean enviarCodigo(String correo, String codigo) {

        try {
            if (API_KEY == null || API_KEY.isBlank()) {
                System.out.println("❌ Falta configurar la variable de entorno BREVO_API_KEY");
                return false;
            }

            String json = """
                    {
                        "sender": {
                            "name": "Galpón Hurtado",
                            "email": "%s"
                        },
                        "to": [
                            {
                                "email": "%s"
                            }
                        ],
                        "subject": "Código de recuperación - Galpón Hurtado",
                        "htmlContent": "<div style='font-family:Arial,sans-serif'><h2>Recuperación de contraseña</h2><p>Has solicitado recuperar tu contraseña.</p><p>Tu código de recuperación es:</p><h1 style='font-size:36px;letter-spacing:8px'>%s</h1><p>Este código es válido durante <b>10 minutos</b>.</p><p>Si tú no solicitaste este código, puedes ignorar este mensaje.</p></div>"
                    }
                    """.formatted(
                    CORREO_REMITENTE,
                    correo,
                    codigo
            );

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL_API))
                    .header("accept", "application/json")
                    .header("api-key", API_KEY)
                    .header("content-type", "application/json")
                    .POST(
                            HttpRequest.BodyPublishers.ofString(json)
                    )
                    .build();

            HttpResponse<String> response =
                    httpClient.send(
                            request,
                            HttpResponse.BodyHandlers.ofString()
                    );

            System.out.println("=================================");
            System.out.println("📧 RESPUESTA SERVICIO DE CORREO");
            System.out.println("Estado HTTP: "
                    + response.statusCode());

            System.out.println("Respuesta: "
                    + response.body());

            System.out.println("=================================");

            return response.statusCode() >= 200
                    && response.statusCode() < 300;

        } catch (Exception e) {

            System.out.println("❌ ERROR ENVIANDO CORREO");

            e.printStackTrace();

            return false;
        }
    }
}