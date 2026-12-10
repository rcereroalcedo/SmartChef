package es.safareyes.smartchef.dto.response;

public record TokenResponse(
        String token,
        String tipo,
        long expiraEnSegundos,
        String nombre,
        String rol) {}
