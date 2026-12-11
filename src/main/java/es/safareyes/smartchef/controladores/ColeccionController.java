package es.safareyes.smartchef.controladores;

import es.safareyes.smartchef.dto.response.ColeccionResponse;
import es.safareyes.smartchef.security.UsuarioDetails;
import es.safareyes.smartchef.servicios.ColeccionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/colecciones")
@RequiredArgsConstructor
public class ColeccionController {

    private final ColeccionService coleccionService;

    @GetMapping
    public List<ColeccionResponse> listar(@AuthenticationPrincipal UsuarioDetails quien) {
        return coleccionService.listar(quien.usuario().getId());
    }

    @PutMapping("/{nombre}/recetas/{recetaId}")
    public ColeccionResponse guardarReceta(
            @PathVariable String nombre,
            @PathVariable Long recetaId,
            @AuthenticationPrincipal UsuarioDetails quien) {
        return coleccionService.guardarReceta(quien.usuario().getId(), nombre, recetaId);
    }
}