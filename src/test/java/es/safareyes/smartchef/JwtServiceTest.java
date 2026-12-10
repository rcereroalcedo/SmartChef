package es.safareyes.smartchef;

import es.safareyes.smartchef.modelos.Rol;
import es.safareyes.smartchef.modelos.Usuario;
import es.safareyes.smartchef.security.JwtService;
import es.safareyes.smartchef.security.UsuarioDetails;
import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jwt.Jwt;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JwtServiceTest {

    @Test
    void generaYValidaUnToken() {
        JwtService jwtService = new JwtService(
                "una-clave-larga-de-al-menos-32-caracteres-para-HS256", 120, "smartchef");

        Usuario usuario = new Usuario();
        usuario.setEmail("chef@smartchef.es");
        usuario.setNombre("Chef Prueba");
        usuario.setRol(Rol.CHEF);

        String token = jwtService.generar(new UsuarioDetails(usuario));
        System.out.println(token);

        Jwt jwt = jwtService.validar(token);
        assertEquals("chef@smartchef.es", jwt.getSubject());
        assertEquals("CHEF", jwt.getClaimAsString("rol"));
    }
}