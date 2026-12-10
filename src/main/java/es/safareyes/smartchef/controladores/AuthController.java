package es.safareyes.smartchef.controladores;

import es.safareyes.smartchef.dto.request.LoginRequest;
import es.safareyes.smartchef.dto.response.TokenResponse;
import es.safareyes.smartchef.security.JwtService;
import es.safareyes.smartchef.security.UsuarioDetails;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest peticion) {
        Authentication autenticacion = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(
                        peticion.email(), peticion.password()));
        UsuarioDetails detalles = (UsuarioDetails) autenticacion.getPrincipal();
        return new TokenResponse(
                jwtService.generar(detalles),
                "Bearer",
                jwtService.getSegundosDeVida(),
                detalles.usuario().getNombre(),
                detalles.usuario().getRol().name());
    }
}
